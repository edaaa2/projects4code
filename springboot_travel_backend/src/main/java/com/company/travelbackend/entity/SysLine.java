package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 旅游线路(SysLine)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_line")
public class SysLine  {
//
@TableId
    private String id;

//温度
    private Integer temperature;
//地理情况
    private String geography;
//名称
    private String name;
//内容
    private String content;
//介绍
    private String introduce;
//图片
    private String images;
//创建者
    private String createBy;
//创建时间
    private Date createTime;
//更新者
    private String updateBy;
//更新时间
    private Date updateTime;



}
