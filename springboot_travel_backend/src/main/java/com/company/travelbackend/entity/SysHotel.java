package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 酒店(SysHotel)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_hotel")
public class SysHotel  {
//
@TableId
    private String id;

//景区id
    private String attractionsId;
//景区
    private String attractions;
//名称
    private String name;
//地址
    private String address;
//介绍
    private String introduce;
//图片
    private String images;
//状态
    private Integer state;
//创建者
    private String createBy;
//创建时间
    private Date createTime;
//更新者
    private String updateBy;
//更新时间
    private Date updateTime;



}
