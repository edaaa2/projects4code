package com.company.travelbackend.entity;

import java.util.Date;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 用户(SysUser)表实体类
 *
 * @author makejava
 * @since 2025-07-15 10:31:00
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_user")
public class SysUser  {
//用户id//
@TableId
    private String id;

//用户名
    private String userName;
//登陆账号
    private String loginAccount;
//用户类型（0：系统 1：用户 2：律师）
    private Integer userType;
//用户邮箱
    private String email;
//手机号码
    private String tel;
//性别（0：男 1：女）
    private Integer sex;
//头像
    private String avatar;
//密码
    private String password;
//盐值
    private String salt;
//帐号状态（0正常 1停用）
    private Integer status;
//最后登录时间
    private Date loginDate;
//密码最后更新时间
    private Date pwdUpdateDate;
//创建者
    private String createBy;
//创建时间
    private Date createTime;
//更新者
    private String updateBy;
//更新时间
    private Date updateTime;
//备注
    private String remark;



}
