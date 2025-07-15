package com.company.travelbackend.service.impl;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.company.travelbackend.entity.User;
import com.company.travelbackend.mapper.UserMapper;
import com.company.travelbackend.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    /**
     * 分页查询用户
     */
    @Override
    public Page<User> getUserPage(User user) {
        Page<User> page = new Page<>(user.getPageNumber(), user.getPageSize());
        return baseMapper.getUserPage(page, user);
    }

}
