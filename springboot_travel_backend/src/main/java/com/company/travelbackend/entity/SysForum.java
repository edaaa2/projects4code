package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 资讯(SysForum)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_forum")
public class SysForum  {
//
@TableId
    private String id;

//标题
    private String title;
//内容
    private String content;
//创建者
    private String createBy;
//创建时间
    private Date createTime;
//更新者
    private String updateBy;
//更新时间
    private Date updateTime;



}
