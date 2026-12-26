package com.gz.tour.service;

import com.gz.tour.entity.Notice;

import java.util.List;

public interface NoticeService {

    /** 前台：展示中的公告 */
    List<Notice> list();

    /** 后台：全部公告 */
    List<Notice> adminList();

    Notice adminDetail(Long id);

    void add(Notice notice);

    void update(Notice notice);

    void delete(Long id);
}
