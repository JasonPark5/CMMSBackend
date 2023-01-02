package com.psm.boot.base.fcm.service;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.MulticastMessage;
import com.psm.boot.base.config.GlobalSettings;
import com.psm.boot.base.fcm.mapper.FcmTokenMapper;
import com.psm.boot.base.fcm.model.FcmMessage;
import com.psm.boot.base.fcm.model.FcmTokenModel;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.auth.oauth2.GoogleCredentials;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.springframework.stereotype.Service;

import static jdk.nashorn.internal.objects.Global.print;

@Service
public class FirebaseCloudMessageService {
	private static final Logger logger = LoggerFactory.getLogger(FirebaseCloudMessageService.class);
	private final String API_URL = "https://fcm.googleapis.com/v1/projects/shms-pwa/messages:send"; // API URL
	private final String API_ADMINKEY = "firebase/firebase-sdk.json"; // json파일경로
	@Autowired
	private GlobalSettings globalSettings;
	@Autowired
	private FcmTokenMapper fcmTokenMapper;

	private final ObjectMapper objectMapper = new ObjectMapper();



	//  2번째 방안 (바베에 요청하기전 다수로) ios 오류
	public void sendPush(String title, String body) throws Exception{

		// Http client 생성
		CloseableHttpClient httpClient = HttpClientBuilder.create().build();
		// 전송방식 POST
		HttpPost httpPost = getFcmHttpPost();
		// FCM 으로 보낼 파라미터 생성
		JSONObject rootObj = null;

		try {

			// 메세지 포맷 JSON 생성
			rootObj = getFcmMessage(title, body);

			// 파라미터 설정 (UTF-8 설정하지 않으면, 한글이 깨진다)
			StringEntity params = new StringEntity(rootObj.toString(), "UTF-8");
			httpPost.setEntity(params);

			// 응답 처리
			HttpResponse httpResponse = httpClient.execute(httpPost);

			// 결과값
			String responseStrJson = EntityUtils.toString(httpResponse.getEntity());
			JSONObject responceJsonObj = new JSONObject(new JSONTokener(responseStrJson));

			// 전송 성공 Count
			int successCount = responceJsonObj.optInt("success");

			// 전송 실패 Count
			int failureCount = responceJsonObj.optInt("failure");

			// 전송 결과 리스트
			JSONArray pushResultList = responceJsonObj.optJSONArray("results");

		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				httpClient.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}


	/**
	 * FCM용 Http Post 객체 반환
	 * @return HttpPost	: FCM용 Http Post
	 */
	private HttpPost getFcmHttpPost(){
		HttpPost httpPost = new HttpPost("https://fcm.googleapis.com/fcm/send");

		// 인증키를 헤더 추가
		httpPost.addHeader("Authorization", "key=AAAAI6GnnOs:APA91bHbfNv12MSUw_4yLiB6fwMo59OLtYHr10xh4KggA6RriDIYHMNm10WEDBRQNZLJPWr9KuQUUwBEk14jY9SEDd-NfNvjR9rJ3DP37mceByJ04kHX_HOYm_tHtOt8SJMLtK1vZToZ");

		// json content type 추가
		httpPost.addHeader("content-type", "application/json");

		return httpPost;
	}

	/**
	 * FCM에 보낼 메세지 JSON을 생성해서 반환한다.
	 * @param title			: 푸시 제목
	 * @param content		: 푸시 내용
	 * @return JSONObject	: FCM Message에 맞는 json 생성
	 */
	private JSONObject getFcmMessage(String title, String content) throws JSONException, Exception {

		// FCM 으로 보낼 파라미터 생성
		JSONObject rootObj = new JSONObject();
		JSONObject dataObj = new JSONObject();
		JSONObject notificationObj = new JSONObject();
		JSONArray regIdList = new JSONArray();

//		notificationObj.put("title", title);
//		notificationObj.put("body", content);

		dataObj.put("title", title);
		dataObj.put("body", content);

		// FCM PUSH를 보낼 TOKEN 값 셋팅 (여러개 put 하면, 여러명에게 보낼 수 있다)
		if (CollectionUtils.isNotEmpty(fcmTokenMapper.getFcmTokens())) {
			for (FcmTokenModel fcmTokenModel : fcmTokenMapper.getFcmTokens()) {
				regIdList.put(fcmTokenModel.getClientToken());
			}
		}
		// json 합치기

		// iOS 시스템 noti를 위해, notification obj으로 감싼다.
		// android도 마찬가지로 시스템 noti로 인식한다.
		// 앱이 종료되어 있을때는 앱 시스템 noti로 작동된다.
		rootObj.put("notification", notificationObj);
		rootObj.put("data", dataObj);
		rootObj.put("registration_ids", regIdList);

		// iOS ASPN 을 위해 content_available을 true로 설정한다.
		// content_available : 메시지가 FCM 연결 서버를 거치지 않고 APN을 통해 자동 알림으로 전송
		rootObj.put("content_available", true);

		return rootObj;
	}


	// 첫번째 방안 ios x
//	public void sendMessageTo(String targetToken, String title, String body) throws IOException {
//		String message = makeMessage(targetToken, title, body);
//
//		OkHttpClient client = new OkHttpClient();
//		RequestBody requestBody = RequestBody.create(message, MediaType.get("application/json; chartset=utf-8"));
//		Request request = new Request.Builder()
//				.url(API_URL)
//				.post(requestBody)
//				.addHeader(HttpHeaders.AUTHORIZATION, "Bearer " + getAccessToken())
//				.addHeader(HttpHeaders.CONTENT_TYPE, "application/json; UTF-8")
//				.build();
//
//		Response response = client.newCall(request).execute();
//		logger.debug(response.body().string());
//	}
//
//	private String makeMessage(String targetToken, String title, String body) throws JsonProcessingException {
//		FcmMessage fcmMessage = FcmMessage.builder()
//				.message(FcmMessage.Message.builder()
//						.token(targetToken)
//						.notification(FcmMessage.Notification.builder()
//								.title(title)
//								.body(body)
//								.image(globalSettings.getAndamiLogoFilePath())
//								.build()
//						)
//						.build()
//				)
//				.validate_only(false)
//				.build();
//		return objectMapper.writeValueAsString(fcmMessage);
//	}
//
//	private String getAccessToken() throws IOException {
//		GoogleCredentials googleCredentials = GoogleCredentials
//				.fromStream(new ClassPathResource(API_ADMINKEY).getInputStream())
//				.createScoped(Arrays.asList("https://www.googleapis.com/auth/cloud-platform"));
//
//		googleCredentials.refreshIfExpired();
//		return googleCredentials.getAccessToken().getTokenValue();
//	}

}
