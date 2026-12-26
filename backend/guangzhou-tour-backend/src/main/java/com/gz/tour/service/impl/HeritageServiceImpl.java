package com.gz.tour.service.impl;

import com.gz.tour.entity.Heritage;
import com.gz.tour.mapper.HeritageMapper;
import com.gz.tour.service.HeritageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeritageServiceImpl implements HeritageService {

    @Autowired
    private HeritageMapper heritageMapper;

    @Override
    public List<Heritage> list() {
        return heritageMapper.selectList();
    }

    @Override
    public Heritage detail(Long id) {
        return heritageMapper.selectById(id);
    }

    @Override
    public void add(Heritage heritage) {
        heritageMapper.insert(heritage);
    }

    @Override
    public void update(Heritage heritage) {
        if (heritageMapper.update(heritage) == 0) {
            throw new IllegalArgumentException("非遗记录不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (heritageMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("非遗记录不存在或已被删除");
        }
    }
}
