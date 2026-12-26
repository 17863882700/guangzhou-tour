package com.gz.tour.mapper;

import com.gz.tour.entity.Notice;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NoticeMapper {

    List<Notice> selectEnabledList();

    /** 后台：查询全部 */
    List<Notice> selectAll();

    Notice selectById(@Param("id") Long id);

    int insert(Notice notice);

    int update(Notice notice);

    int deleteById(@Param("id") Long id);
}
