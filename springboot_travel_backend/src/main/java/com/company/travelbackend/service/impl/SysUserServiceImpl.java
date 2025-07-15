package com.company.travelbackend.service.impl;
import com.company.travelbackend.entity.SysUser;
import com.company.travelbackend.service.SysUserService;
import com.company.travelbackend.mapper.SysUserMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 用户(SysUser)表服务实现类
 *
 * @author makejava
 * @since 2025-07-15 10:31:00
 */
@Service("sysUserService")
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

}
