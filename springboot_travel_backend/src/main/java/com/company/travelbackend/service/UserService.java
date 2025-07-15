package com.company.travelbackend.service;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.company.travelbackend.entity.User;

public interface UserService extends IService<User> {

    /**
     * 分页查询用户
     * @param apeUser
     * @return
     */
    Page<User> getUserPage(User apeUser);

}
