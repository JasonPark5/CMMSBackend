package com.psm.boot.base.utils;

import com.psm.boot.base.utils.model.MailLog;
import com.psm.boot.base.utils.model.MailResult;
import com.psm.boot.base.utils.model.MailVo;
import com.psm.boot.sys.mapper.MailMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;

import javax.annotation.PostConstruct;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

public class SendMailUtil {

    private static final Logger logger = LoggerFactory.getLogger(SendMailUtil.class);

    private static final String SMTP_HOST_NAME = "192.168.0.1";
    private static final String SMTP_PORT = "25";

	@Autowired
	private MailMapper mapper;
	private static MailMapper staticMapper;
	@PostConstruct
	private void initStatic() {
		staticMapper = this.mapper;
	}

    @Value("${spring.profiles.active}")
    private static String springProfiles;
    @Value("${mail.userName}")
    private static String userName;
    @Value("${mail.userPass}")
    private static String userPass;
    /**
     * 파일내용가져오기
     *
     * @param fileName
     * @return
     * @throws IOException 
     */
    private static String getFileContent(String fileName) throws IOException {
        StringBuffer sb = new StringBuffer();
        BufferedReader reader = null;
        try {
            ClassPathResource classPathResource = new ClassPathResource("mail/" + fileName);
            InputStream inputStream = classPathResource.getInputStream();
            reader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));

            String line = null;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }

        } catch (Exception e) {
            logger.error("error");
        } finally {
            reader.close();
        }
        return sb.toString();
    }

    /**
     * 메일HTML 내용만들기
     *
     * @param subTitle
     * @param mailDesc
     * @param mailContent
     * @param linkVisible
     * @return
     * @throws Exception
     */
    public static String makeMailContent(String mailContent) throws Exception {
        String content = getFileContent("common.html");
        logger.error("## html content : " + content);

        if (content != null && !"".equals(content)) {
            content = content.replace("[$MAIL_CONTENT$]", mailContent);
            return content;
        } else {
            return mailContent;
        }

    }

    /**
     * 메일 전송
     *
     * @param mailVo
     * @return
     * @throws MessagingException
     */
    public static MailResult sendMail(MailVo mailVo) {
        MailResult result = new MailResult();

        try {
            String active = springProfiles;

            if ("dev".equals(active)) {
                result.setResultCd("SUCCESS"); // 결과코드
                result.setResultMsg("개발은 메일 서비스 이용에 제한됩니다."); // 결과메세지
            } else {
                try {
                    Properties props = new Properties();
                    props.put("mail.smtp.host", SMTP_HOST_NAME);
                    props.put("mail.smtp.port", SMTP_PORT);
                    Session session = Session.getInstance(props, new javax.mail.Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(userName, userPass);
                        }
                    });

                    MimeMessage msg = new MimeMessage(session);
                    msg.setFrom(new InternetAddress(mailVo.getSenderEmail()));

                    String[] recipients = mailVo.getRecipientsEmailAddress();
                    InternetAddress[] addressTo = new InternetAddress[recipients.length];
                    int i = 0;
                    for (String recipient : recipients) {
                        addressTo[i] = new InternetAddress(recipient);
                        i++;
                    }
                    msg.setRecipients(Message.RecipientType.TO, addressTo);
                    msg.setSubject(mailVo.getTitle(), "utf-8");
                    msg.setContent(makeMailContent(mailVo.getContents()), "text/html;charset=euc-kr");
                    msg.setHeader("Content-Transfer-Encoding", "base64");

                    Transport transport = session.getTransport();

                    try {
                        Transport.send(msg);

                        result.setResultCd("SUCCESS"); // 결과코드
                        result.setResultMsg("메일이 성공적으로 발송되었습니다."); // 결과메세지
                    } catch (Exception e) {
                        result.setResultCd("FAILURE"); // 결과코드
                        result.setResultMsg("메일이 발송중 오류가 발생했습니다."); // 결과메세지
                    } finally {
                        transport.close();
                    }
                } catch (Exception e) {
                    result.setResultCd("FAILURE"); // 결과코드
                    result.setResultMsg("메일이 발송중 오류가 발생했습니다. "); // 결과메세지
                } finally {
                    // 메일 로그
        			try {
        				insertMailLog(mailVo, result);
        			} catch (Exception e) {
        				e.printStackTrace();
        			}
                }
            }
        } catch (Exception e) {
            result.setResultCd("FAILURE"); // 결과코드
            result.setResultMsg("메일이 발송중 오류가 발생했습니다."); // 결과메세지
        }
        return result;
    }

    /**
     * @throws Exception 
     * 메일 로그
     *
     * @param MailVo, MailResult
     * @return
     * @throws 
     */
    public static void insertMailLog(MailVo mailVo, MailResult result) throws Exception {
        // 메일 로그
        MailLog mailLog = new MailLog();
        mailLog.setSenderId("ehs");
        mailLog.setSenderEmail(mailVo.getSenderEmail());
        mailLog.setReceiverId(String.join(", ", mailVo.getRecipientsId()));
        mailLog.setReceiverEmail(String.join(", ", mailVo.getRecipientsEmailAddress()));
        mailLog.setTitle(mailVo.getTitle());
        mailLog.setContents(mailVo.getContents());
        mailLog.setContentHtml(makeMailContent(mailVo.getContents()));
        mailLog.setSendYn("SUCCESS".equals(result.getResultCd()) ? "Y" : "N");
        mailLog.setFailDesc(
        		!"SUCCESS".equals(result.getResultCd()) ? 
        				result.getResultMsg() : ""
        );
        
        try {
			staticMapper.insertMailLog(mailLog);
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
}
