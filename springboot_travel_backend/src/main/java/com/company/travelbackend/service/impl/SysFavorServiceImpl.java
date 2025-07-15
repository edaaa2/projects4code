package com.company.travelbackend.service.impl;
import com.company.travelbackend.entity.SysFavor;
import com.company.travelbackend.service.SysFavorService;
import com.company.travelbackend.mapper.SysFavorMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 收藏(SysFavor)表服务实现类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@Service("sysFavorService")
public class SysFavorServiceImpl extends ServiceImpl<SysFavorMapper, SysFavor> implements SysFavorService {

}
