package com.psm.boot.sys.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.NoticeCriteria;
import com.psm.boot.sys.model.NoticeModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface NoticeMapper {
	List<NoticeModel> getMainNoticePops(NoticeCriteria defaultParam) throws Exception;
	List<NoticeModel> getNotices(NoticeCriteria defaultParam) throws Exception;
	NoticeModel getNotice(NoticeCriteria defaultParam) throws Exception;
	int insertNotice(NoticeModel model) throws Exception;
	int updateNotice(NoticeModel model) throws Exception;
	int deleteNotice(@Param("sysNoticeId") String sysNoticeId) throws Exception;
}