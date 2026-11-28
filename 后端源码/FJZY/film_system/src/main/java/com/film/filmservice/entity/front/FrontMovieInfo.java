package com.film.filmservice.entity.front;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FrontMovieInfo {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "电影ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "电影名称")
    private String movieName;

    @ApiModelProperty(value = "电影简介")
    private String movieDescription;

    @ApiModelProperty(value = "电影地区")
    private String movieRegion;

    @ApiModelProperty(value = "电影类型")
    private Integer movieType;

    @ApiModelProperty(value = "电影评分")
    private BigDecimal movieScore;

    @ApiModelProperty(value = "电影主演")
    private String movieAuthor;

    @ApiModelProperty(value = "总时长")
    private Integer movieTime;

    @ApiModelProperty(value = "宣传海报")
    private String movieImg;

    @ApiModelProperty(value = "状态，0位正常，1为删除")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty(value = "年份")
    private Integer movieYear;

    @ApiModelProperty(value = "电影相关预告和混剪视频链接")
    private String video;

    @ApiModelProperty(value = "网盘资源链接")
    private String netdisk;


    @ApiModelProperty(value = "电影相关预告和混剪视频链接")
    private String video2;

    @ApiModelProperty(value = "网盘资源链接")
    private String netdisk2;

}
