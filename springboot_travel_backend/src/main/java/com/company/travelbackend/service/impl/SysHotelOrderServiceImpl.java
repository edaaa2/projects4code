package com.company.travelbackend.service.impl;
import com.company.travelbackend.entity.SysHotelOrder;
import com.company.travelbackend.service.SysHotelOrderService;
import com.company.travelbackend.mapper.SysHotelOrderMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 酒店预约(SysHotelOrder)表服务实现类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@Service("sysHotelOrderService")
public class SysHotelOrderServiceImpl extends ServiceImpl<SysHotelOrderMapper, SysHotelOrder> implements SysHotelOrderService {

}
