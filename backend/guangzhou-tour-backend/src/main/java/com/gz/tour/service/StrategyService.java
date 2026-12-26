package com.gz.tour.service;

import com.gz.tour.entity.Strategy;

import java.util.List;

public interface StrategyService {

    /** 前台：已发布攻略列表 */
    List<Strategy> list();

    Strategy detail(Long id);

    /** 后台：全部攻略（含草稿） */
    List<Strategy> adminList();

    Strategy adminDetail(Long id);

    void add(Strategy strategy);

    void update(Strategy strategy);

    void delete(Long id);
}
