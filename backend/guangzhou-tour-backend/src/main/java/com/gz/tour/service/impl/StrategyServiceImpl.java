package com.gz.tour.service.impl;

import com.gz.tour.entity.Strategy;
import com.gz.tour.mapper.StrategyMapper;
import com.gz.tour.service.StrategyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StrategyServiceImpl implements StrategyService {

    @Autowired
    private StrategyMapper strategyMapper;

    @Override
    public List<Strategy> list() {
        return strategyMapper.selectPublishedList();
    }

    @Override
    public Strategy detail(Long id) {
        Strategy strategy = strategyMapper.selectById(id);
        if (strategy != null && strategy.getPublishStatus() == 1) {
            strategyMapper.incrementViews(id);
            strategy.setViews(strategy.getViews() + 1);
        }
        return strategy;
    }

    @Override
    public List<Strategy> adminList() {
        return strategyMapper.selectAll();
    }

    @Override
    public Strategy adminDetail(Long id) {
        return strategyMapper.selectById(id);
    }

    @Override
    public void add(Strategy strategy) {
        strategyMapper.insert(strategy);
    }

    @Override
    public void update(Strategy strategy) {
        if (strategyMapper.update(strategy) == 0) {
            throw new IllegalArgumentException("攻略不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (strategyMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("攻略不存在或已被删除");
        }
    }
}
