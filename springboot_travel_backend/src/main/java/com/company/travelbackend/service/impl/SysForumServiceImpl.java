package com.company.travelbackend.service.impl;
import com.company.travelbackend.entity.SysForum;
import com.company.travelbackend.service.SysForumService;
import com.company.travelbackend.mapper.SysForumMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 资讯(SysForum)表服务实现类
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@Service("sysForumService")
public class SysForumServiceImpl extends ServiceImpl<SysForumMapper, SysForum> implements SysForumService {

}
