package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动公告（对应 notice 表）
 */
@Data
public class Notice {

    private Long id;

    private String title;

    private String content;

    private LocalDateTime publishTime;

    /** 是否展示: 1 是 0 否 */
    private Integer enabled;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
