package com.company.travelbackend.mapper;



import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper extends BaseMapper<User> {

    /**
     * 分页查询用户
     * @param page
     * @param apeUser
     * @return
     */
    Page<User> getUserPage(Page<User> page, @Param("ew") User apeUser);

}
