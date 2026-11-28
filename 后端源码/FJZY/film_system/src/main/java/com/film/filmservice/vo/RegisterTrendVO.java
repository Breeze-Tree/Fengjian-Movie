package com.film.filmservice.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterTrendVO {

    // 注意：这些字段名需要和SQL查询的别名一致
    private String month;    // 对应SQL中的别名 "month"
    private Integer count;   // 对应SQL中的别名 "count"

    // 如果不需要Lombok，手动添加getter/setter
    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}