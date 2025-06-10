package com.psm.boot.sys.service;

import com.psm.boot.sys.controller.NoticeCriteria;
import com.psm.boot.sys.mapper.NoticeMapper;
import com.psm.boot.sys.model.NoticeModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class NoticeService {
	@Autowired
	private NoticeMapper noticeMapper;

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
		noticeMapper.updateNotice(model);
	}

	public int deleteNotice(String sysNoticeId) throws Exception {
		return noticeMapper.deleteNotice(sysNoticeId);
	}
}