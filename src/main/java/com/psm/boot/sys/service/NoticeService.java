package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.fcm.mapper.FcmTokenMapper;
import com.psm.boot.base.fcm.service.FirebaseCloudMessageService;
import com.psm.boot.sys.controller.NoticeCriteria;
import com.psm.boot.sys.mapper.NoticeMapper;
import com.psm.boot.sys.model.NoticeModel;

@Service
@Transactional
public class NoticeService {
	@Autowired
	private NoticeMapper noticeMapper;
	@Autowired
	private FcmTokenMapper fcmTokenMapper;
	@Autowired
	private FirebaseCloudMessageService firebaseCloudMessageService;

    public List<NoticeModel> getMainNoticePops(NoticeCriteria defaultParam) throws Exception {
		return noticeMapper.getMainNoticePops(defaultParam);
    }

    public List<NoticeModel> getNotices(NoticeCriteria defaultParam) throws Exception {
		return noticeMapper.getNotices(defaultParam);
    }

    public NoticeModel getNotice(NoticeCriteria defaultParam, String sysNoticeId) throws Exception {
    	defaultParam.setSysNoticeId(sysNoticeId);
    	return noticeMapper.getNotice(defaultParam);
    }

	public void insertNotice(NoticeModel model) throws Exception {
		noticeMapper.insertNotice(model);
	}

	public void updateNotice(NoticeModel model) throws Exception {
		// 푸시 적용 test
		firebaseCloudMessageService.sendPush("공지사항", "공지사항이 신규로 등록되었습니다.");
//		if (CollectionUtils.isNotEmpty(fcmTokenMapper.getFcmTokens())) {
//			for (FcmTokenModel fcmTokenModel : fcmTokenMapper.getFcmTokens()) {
//				firebaseCloudMessageService.sendMessageTo(fcmTokenModel.getClientToken(),
//						"공지사항", "공지사항이 신규로 등록되었습니다.");
//			}
//		}
		noticeMapper.updateNotice(model);
	}

	public int deleteNotice(String sysNoticeId) throws Exception {
		return noticeMapper.deleteNotice(sysNoticeId);
	}
}