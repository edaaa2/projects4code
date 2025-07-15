package com.company.travelbackend.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.Result;
import com.company.travelbackend.entity.SysForum;
import com.company.travelbackend.service.SysForumService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 资讯Controller
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Controller
@ResponseBody
@RequestMapping("forum")
public class SysForumController {

    @Resource
    private SysForumService sysForumService;

    /**
     * 分页获取资讯
     */
    @PostMapping("getSysForumPage")
    public Result getSysForumPage(@RequestBody SysForum sysForum) {
        Page<SysForum> page = new Page<>(sysForum.getPageNumber(), sysForum.getPageSize());
        QueryWrapper<SysForum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(sysForum.getTitle()), SysForum::getTitle, sysForum.getTitle())
                .orderByDesc(SysForum::getCreateTime);
        Page<SysForum> sysForumPage = sysForumService.page(page, queryWrapper);
        return Result.success(sysForumPage);
    }

    /**
     * 根据id获取资讯
     */

    /**
     * 保存资讯
     */


    /**
     * 编辑资讯
     */


    /**
     * 删除资讯
     */
    @GetMapping("removeSysForum")
    public Result removeSysForum(@RequestParam("ids") String ids) {
        if (StringUtils.isNotBlank(ids)) {
            String[] asList = ids.split(",");
            for (String id : asList) {
                sysForumService.removeById(id);
            }
            return Result.success();
        } else {
            return Result.fail("资讯id不能为空！");
        }
    }

}
