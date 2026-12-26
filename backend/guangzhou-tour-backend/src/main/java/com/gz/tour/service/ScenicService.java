package com.gz.tour.service;

import com.gz.tour.entity.Scenic;

import java.util.List;

/**
 * 景点业务接口
 */
public interface ScenicService {

    /** 景点列表（可按行政区、关键词筛选） */
    List<Scenic> list(String district, String keyword);

    /** 景点详情（浏览量 +1） */
    Scenic detail(Long id);

    /** 后台：按 ID 查询（不增加浏览量） */
    Scenic adminDetail(Long id);

    /** 后台：新增景点 */
    void add(Scenic scenic);

    /** 后台：更新景点 */
    void update(Scenic scenic);

    /** 后台：删除景点 */
    void delete(Long id);
}
