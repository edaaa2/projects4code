package com.company.travelbackend.service.impl;
import com.company.travelbackend.entity.SysComments;
import com.company.travelbackend.service.SysCommentsService;
import com.company.travelbackend.mapper.SysCommentsMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 景点评论(SysComments)表服务实现类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@Service("sysCommentsService")
public class SysCommentsServiceImpl extends ServiceImpl<SysCommentsMapper, SysComments> implements SysCommentsService {

}
