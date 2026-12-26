package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 游玩攻略（对应 strategy 表）
 */
@Data
public class Strategy {

    private Long id;

    private String title;

    private String cover;

    private String content;

    private String author;

    private Long views;

    /** 发布状态: 1 已发布 0 草稿 */
    private Integer publishStatus;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
