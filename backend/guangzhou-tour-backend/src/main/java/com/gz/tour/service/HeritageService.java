package com.gz.tour.service;

import com.gz.tour.entity.Heritage;

import java.util.List;

public interface HeritageService {

    List<Heritage> list();

    Heritage detail(Long id);

    void add(Heritage heritage);

    void update(Heritage heritage);

    void delete(Long id);
}
