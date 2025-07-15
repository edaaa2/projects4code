package com.company.travelbackend.entity;


import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 房型(SysHotelItem)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_hotel_item")
public class SysHotelItem  {
//
@TableId
    private String id;

//酒店id
    private String hotelId;
//名称
    private String name;
//价格
    private Object price;
//数量
    private Integer num;



}
