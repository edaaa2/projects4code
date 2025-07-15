package com.company.travelbackend.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 收藏(SysFavor)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_favor")
public class SysFavor  {
//
@TableId
    private String id;

//路线id
    private String lineId;
//名称
    private String name;
//介绍
    private String introduce;
//图片
    private String images;
//用户id
    private String userId;



}
