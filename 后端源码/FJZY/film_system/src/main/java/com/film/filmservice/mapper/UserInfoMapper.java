package com.film.filmservice.mapper;

import com.film.filmservice.entity.UserInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 风间
 * @since 2023-07-28
 */
@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {

    Integer countRegisterDay(String day);
    /**
     * 查询指定时间范围内的注册趋势
     */
    List<Map<String, Object>> selectRecentRegisterTrend(
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}
