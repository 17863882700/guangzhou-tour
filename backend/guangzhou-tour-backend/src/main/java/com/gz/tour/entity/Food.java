package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 岭南美食（对应 food 表）
 */
@Data
public class Food {

    private Long id;

    private String name;

    /** 分类: 早茶/糖水/粤式菜品等 */
    private String category;

    /** 美食文化故事 / 来源介绍 */
    private String story;

    private String image;

    /** 图集，逗号分隔 */
    private String images;

    private Integer sort;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
