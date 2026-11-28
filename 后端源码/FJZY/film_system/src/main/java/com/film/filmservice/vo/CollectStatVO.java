package com.film.filmservice.vo;
import lombok.Data;

public class CollectStatVO {
    private String typeName;  // 电影类型名
    private Integer count;    // 该类型的收藏数量

    public CollectStatVO() {}

    public CollectStatVO(String typeName, Integer count) {
        this.typeName = typeName;
        this.count = count;
    }

    // Getter和Setter
    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
