package com.gz.tour.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 景点实体（对应 scenic 表）
 */
@Data
public class Scenic {

    private Long id;

    /** 景点名称 */
    private String name;

    /** 行政区 */
    private String district;

    /** 景点介绍 */
    private String intro;

    /** 开放时间 */
    private String openTime;

    /** 门票价格 */
    private BigDecimal ticketPrice;

    /** 游玩亮点 */
    private String highlight;

    /** 图集，逗号分隔 */
    private String images;

    /** 访问热度（浏览量） */
    private Long views;

    /** 排序权重 */
    private Integer sort;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
