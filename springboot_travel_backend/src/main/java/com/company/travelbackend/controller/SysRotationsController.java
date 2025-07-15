package com.company.travelbackend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.company.travelbackend.entity.Result;
import com.company.travelbackend.entity.SysRotations;
import com.company.travelbackend.service.SysRotationsService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 轮播图Controller
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Controller
@ResponseBody
@RequestMapping("rotations")
public class SysRotationsController {

    @Autowired
    private SysRotationsService sysRotationsService;

    /**
     * 分页获取轮播图
     */
    @PostMapping("getSysRotationsPage")
    public Result getSysRotationsPage(@RequestBody SysRotations sysRotations) {
        Page<SysRotations> page = new Page<>(sysRotations.getPageNumber(), sysRotations.getPageSize());
        QueryWrapper<SysRotations> queryWrapper = new QueryWrapper<>();
        Page<SysRotations> sysRotationsPage = sysRotationsService.page(page, queryWrapper);
        return Result.success(sysRotationsPage);
    }

    @GetMapping("getSysRotationsList")
    public Result getSysRotationsList() {
        List<SysRotations> rotationsList = sysRotationsService.list();
        return Result.success(rotationsList);
    }

    /**
     * 根据id获取轮播图
     */


    /**
     * 保存轮播图
     */


    /**
     * 编辑轮播图
     */


    /**
     * 删除轮播图
     */
    @GetMapping("removeSysRotations")
    public Result removeSysRotations(@RequestParam("ids") String ids) {
        if (StringUtils.isNotBlank(ids)) {
            String[] asList = ids.split(",");
            for (String id : asList) {
                sysRotationsService.removeById(id);
            }
            return Result.success();
        } else {
            return Result.fail("轮播图id不能为空！");
        }
    }

}
