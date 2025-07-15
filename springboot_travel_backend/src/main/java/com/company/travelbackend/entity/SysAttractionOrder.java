package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 景点预约(SysAttractionOrder)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:58
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_attraction_order")
public class SysAttractionOrder  {
//
@TableId
    private String id;

//景点id
    private String attractionsId;
//名称
    private String name;
//简介
    private String introduce;
//图片
    private String images;
//人数
    private Integer num;
//预约时间
    private Date time;
//信息
    private String people;
//状态
    private Integer state;
//用户id
    private String userId;
//创建者
    private String createBy;
//创建时间
    private Date createTime;
//更新者
    private String updateBy;
//更新时间
    private Date updateTime;



}
