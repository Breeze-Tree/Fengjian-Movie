package com.film.filmservice.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.*;

import com.fasterxml.jackson.core.type.TypeReference;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.util.StringUtils;

/**
 * <p>
 * 
 * </p>
 *
 * @author 风间
 * @since 2023-08-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("movie_info")
@ApiModel(value="MovieInfo对象", description="")
public class MovieInfo implements Serializable {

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

    @ApiModelProperty(value = "电影相关预告和混剪视频链接")
    private String video2;

    @ApiModelProperty(value = "电影相关预告和混剪视频链接")
    private String video3;

    @ApiModelProperty(value = "网盘资源链接")
    private String netdisk;

    @ApiModelProperty(value = "网盘资源链接")
    private String netdisk2;



    @ApiModelProperty(value = "每个电影点击数")
    @TableField("click_num")
    @JsonProperty("click_num")  // JSON序列化用下划线
    private Integer clickNum = 0;  // 设置默认值


    // ========== 新增字段 ==========
    @ApiModelProperty(value = "视频集数（JSON格式）")
    @TableField("video_episodes")
    private String videoEpisodes;

    /**
     * 获取视频集数列表
     * @return 视频集数列表
     */
    public List<VideoEpisode> getVideoEpisodeList() {
        if (!StringUtils.hasText(videoEpisodes)) {
            return new ArrayList<>();
        }
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(videoEpisodes, new TypeReference<List<VideoEpisode>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * 设置视频集数列表
     * @param episodes 视频集数列表
     */
    public void setVideoEpisodeList(List<VideoEpisode> episodes) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            this.videoEpisodes = objectMapper.writeValueAsString(episodes);
        } catch (Exception e) {
            e.printStackTrace();
            this.videoEpisodes = "[]";
        }
    }

    /**
     * 视频集数对象
     */
    @Data
    public static class VideoEpisode {
        @ApiModelProperty(value = "集数标题")
        private String title;

        @ApiModelProperty(value = "视频地址")
        private String url;

        @ApiModelProperty(value = "视频时长（格式：HH:mm:ss 或 mm:ss）")
        private String duration;

        @ApiModelProperty(value = "集数编号")
        private Integer episodeNumber;
    }

}
