package com.company.travelbackend.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 轮播图(SysRotations)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:31:00
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_rotations")
public class SysRotations  {
//
@TableId
    private String id;

//图片
    private String image;



}
