package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 酒店预约(SysHotelOrder)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_hotel_order")
public class SysHotelOrder  {
//
@TableId
    private String id;

//酒店id
    private String hotelId;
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
//房型id
    private String itemId;
//房型
    private String itemName;
//价格
    private Object price;
//创建者
    private String createBy;
//创建时间
    private Date createTime;
//更新者
    private String updateBy;
//更新时间
    private Date updateTime;



}
