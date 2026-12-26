package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 非遗文化（对应 heritage 表）
 */
@Data
public class Heritage {

    private Long id;

    private String name;

    /** 类别: 广绣/广彩/醒狮/粤剧 */
    private String category;

    /** 图文科普介绍 */
    private String intro;

    /** 文化时间线演变 */
    private String timeline;

    /** 短视频嵌入地址 */
    private String videoUrl;

    private String image;

    private Integer sort;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
