package com.gz.tour.service.impl;

import com.gz.tour.entity.Banner;
import com.gz.tour.mapper.BannerMapper;
import com.gz.tour.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BannerServiceImpl implements BannerService {

    @Autowired
    private BannerMapper bannerMapper;

    @Override
    public List<Banner> list() {
        return bannerMapper.selectEnabledList();
    }

    @Override
    public List<Banner> adminList() {
        return bannerMapper.selectAll();
    }

    @Override
    public Banner adminDetail(Long id) {
        return bannerMapper.selectById(id);
    }

    @Override
    public void add(Banner banner) {
        bannerMapper.insert(banner);
    }

    @Override
    public void update(Banner banner) {
        if (bannerMapper.update(banner) == 0) {
            throw new IllegalArgumentException("轮播图不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (bannerMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("轮播图不存在或已被删除");
        }
    }
}
