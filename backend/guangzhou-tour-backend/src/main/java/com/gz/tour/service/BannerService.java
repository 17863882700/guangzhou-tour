package com.gz.tour.service;

import com.gz.tour.entity.Banner;

import java.util.List;

public interface BannerService {

    /** 前台：启用中的轮播 */
    List<Banner> list();

    /** 后台：全部轮播 */
    List<Banner> adminList();

    Banner adminDetail(Long id);

    void add(Banner banner);

    void update(Banner banner);

    void delete(Long id);
}
