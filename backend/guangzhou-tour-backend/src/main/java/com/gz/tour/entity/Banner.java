package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 首页轮播图（对应 banner 表）
 */
@Data
public class Banner {

    private Long id;

    private String title;

    private String imageUrl;

    private String linkUrl;

    private Integer sort;

    /** 是否启用: 1 是 0 否 */
    private Integer enabled;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
