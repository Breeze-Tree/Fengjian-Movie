package com.film.filmservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author 风间
 * @since 2023-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="MovieClassf对象", description="")
public class MovieClassf implements Serializable {

    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value = "电影分类id")
    @TableId(value = "id", type = IdType.ID_WORKER_STR)
    private Integer id;

    @ApiModelProperty(value = "分类名称")
    private String className;

    @ApiModelProperty(value = "父id")
    private Integer fid;

    @ApiModelProperty(value = "地区")
    private String classRegion;

    @ApiModelProperty(value = "电影上映时间")
    private String classYear;

    @ApiModelProperty(value = "分类级别id")
    private String parentId;

}
