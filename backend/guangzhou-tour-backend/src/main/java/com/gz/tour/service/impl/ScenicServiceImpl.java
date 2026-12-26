package com.gz.tour.service.impl;

import com.gz.tour.entity.Scenic;
import com.gz.tour.mapper.ScenicMapper;
import com.gz.tour.service.ScenicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 景点业务实现
 */
@Service
public class ScenicServiceImpl implements ScenicService {

    @Autowired
    private ScenicMapper scenicMapper;

    @Override
    public List<Scenic> list(String district, String keyword) {
        return scenicMapper.selectList(district, keyword);
    }

    @Override
    public Scenic detail(Long id) {
        Scenic scenic = scenicMapper.selectById(id);
        if (scenic != null) {
            scenicMapper.incrementViews(id);
            scenic.setViews(scenic.getViews() + 1);
        }
        return scenic;
    }

    @Override
    public Scenic adminDetail(Long id) {
        return scenicMapper.selectById(id);
    }

    @Override
    public void add(Scenic scenic) {
        scenicMapper.insert(scenic);
    }

    @Override
    public void update(Scenic scenic) {
        if (scenicMapper.update(scenic) == 0) {
            throw new IllegalArgumentException("景点不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (scenicMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("景点不存在或已被删除");
        }
    }
}
