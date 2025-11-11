package com.company.travelbackend.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.Result;
import com.company.travelbackend.entity.SysFavor;
import com.company.travelbackend.entity.SysLine;
import com.company.travelbackend.enums.ResultCode;
import com.company.travelbackend.service.SysFavorService;
import com.company.travelbackend.service.SysLineService;
import com.company.travelbackend.utils.TokenUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 收藏Controller
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Controller
@ResponseBody
@RequestMapping("favor")
public class SysFavorController {

    @Resource
    private SysFavorService sysFavorService;
    @Resource
    private SysLineService sysLineService;

    /**
     * 分页获取收藏
     */
    @PostMapping("getSysFavorPage")
    public Result getSysFavorPage(@RequestBody SysFavor sysFavor) {
        Page<SysFavor> page = new Page<>(sysFavor.getPageNumber(), sysFavor.getPageSize());
        QueryWrapper<SysFavor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(sysFavor.getLineId()), SysFavor::getLineId, sysFavor.getLineId())
                .eq(StringUtils.isNotBlank(sysFavor.getName()), SysFavor::getName, sysFavor.getName())
                .eq(StringUtils.isNotBlank(sysFavor.getIntroduce()), SysFavor::getIntroduce, sysFavor.getIntroduce())
                .eq(StringUtils.isNotBlank(sysFavor.getImages()), SysFavor::getImages, sysFavor.getImages())
                .eq(StringUtils.isNotBlank(sysFavor.getUserId()), SysFavor::getUserId, sysFavor.getUserId());
        Page<SysFavor> sysFavorPage = sysFavorService.page(page, queryWrapper);
        return Result.success(sysFavorPage);
    }

    @GetMapping("getSysFavor")
    public Result getSysFavor(@RequestParam("id") String id) {
        String userIdByToken = TokenUtils.getUserIdByToken();
        QueryWrapper<SysFavor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysFavor::getUserId, userIdByToken)
                .eq(SysFavor::getLineId, id).last("limit 1");
        SysFavor favor = sysFavorService.getOne(queryWrapper);
        if (favor != null) {
            return Result.success(favor);
        } else {
            return Result.fail();
        }
    }

    /**
     * 根据id获取收藏
     */
    @GetMapping("getSysFavorById")
    public Result getSysFavorById(@RequestParam("id") String id){
        SysFavor sysFavor = sysFavorService.getById(id);
        return Result.success(sysFavor);
    }


    /**
     * 保存收藏
     */
    @PostMapping("saveSysFavor")
    public Result saveSysFavor(@RequestBody SysFavor sysFavor) {
        sysFavor.setUserId(TokenUtils.getUserIdByToken());
        SysLine line = sysLineService.getById(sysFavor.getLineId());
        sysFavor.setName(line.getName());
        sysFavor.setIntroduce(line.getIntroduce());
        sysFavor.setImages(line.getImages());
        boolean save = sysFavorService.save(sysFavor);
        if (save) {
            return Result.success();
        } else {
            return Result.fail(ResultCode.COMMON_DATA_OPTION_ERROR.getMessage());
        }
    }

    /**
     * 编辑收藏
     */
    @PostMapping("editSysFavor")
    public Result editSysFavor(@RequestBody SysFavor sysFavor) {
        // 获取当前用户ID
        sysFavor.setUserId(TokenUtils.getUserIdByToken());

        // 先检查是否已经存在该收藏
        QueryWrapper<SysFavor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SysFavor::getUserId, sysFavor.getUserId())
                .eq(SysFavor::getId, sysFavor.getId());
        SysFavor existingFavor = sysFavorService.getOne(queryWrapper);

        // 如果存在，执行更新操作
        if (existingFavor != null) {
            // 根据传入的lineId获取新的收藏信息
            SysLine line = sysLineService.getById(sysFavor.getLineId());
            sysFavor.setName(line.getName());
            sysFavor.setIntroduce(line.getIntroduce());
            sysFavor.setImages(line.getImages());

            // 执行更新操作
            boolean update = sysFavorService.updateById(sysFavor);
            if (update) {
                return Result.success("收藏编辑成功");
            } else {
                return Result.fail("收藏编辑失败");
            }
        } else {
            return Result.fail("该收藏不存在");
        }
    }


    /**
     * 删除收藏
     */
    @GetMapping("removeSysFavor")
    public Result removeSysFavor(@RequestParam("ids") String ids) {
        if (StringUtils.isNotBlank(ids)) {
            String[] asList = ids.split(",");
            for (String id : asList) {
                sysFavorService.removeById(id);
            }
            return Result.success();
        } else {
            return Result.fail("收藏id不能为空！");
        }
    }

}
