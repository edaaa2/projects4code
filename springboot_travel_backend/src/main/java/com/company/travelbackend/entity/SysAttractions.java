package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 景点(SysAttractions)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_attractions")
public class SysAttractions  {
//
@TableId
    private String id;

//名称
    private String name;
//价格
    private Object price;
//简介
    private String introduce;
//介绍
    private String content;
//库存
    private Integer num;
//实名
    private Integer realName;
//图片
    private String images;
//预约须知
    private String open;
//入园时间
    private String time;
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
