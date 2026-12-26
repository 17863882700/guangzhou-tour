package com.gz.tour.service.impl;

import com.gz.tour.entity.Notice;
import com.gz.tour.mapper.NoticeMapper;
import com.gz.tour.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public List<Notice> list() {
        return noticeMapper.selectEnabledList();
    }

    @Override
    public List<Notice> adminList() {
        return noticeMapper.selectAll();
    }

    @Override
    public Notice adminDetail(Long id) {
        return noticeMapper.selectById(id);
    }

    @Override
    public void add(Notice notice) {
        noticeMapper.insert(notice);
    }

    @Override
    public void update(Notice notice) {
        if (noticeMapper.update(notice) == 0) {
            throw new IllegalArgumentException("公告不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (noticeMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("公告不存在或已被删除");
        }
    }
}
