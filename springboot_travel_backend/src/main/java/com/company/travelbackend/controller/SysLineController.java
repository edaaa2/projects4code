package com.company.travelbackend.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.Result;
import com.company.travelbackend.entity.SysFavor;
import com.company.travelbackend.entity.SysLine;
import com.company.travelbackend.service.SysFavorService;
import com.company.travelbackend.service.SysLineService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 旅游线路Controller
 *
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Controller
@ResponseBody
@RequestMapping("line")
public class SysLineController {

    @Resource
    private SysLineService sysLineService;
    @Resource
    private SysFavorService sysFavorService;

    /**
     * 分页获取旅游线路
     */
    @PostMapping("getSysLinePage")
    public Result getSysLinePage(@RequestBody SysLine sysLine) {
        Page<SysLine> page = new Page<>(sysLine.getPageNumber(), sysLine.getPageSize());
        QueryWrapper<SysLine> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(sysLine.getName()), SysLine::getName, sysLine.getName())
                .like(StringUtils.isNotBlank(sysLine.getGeography()), SysLine::getGeography, sysLine.getGeography())
                .eq(sysLine.getUpdateTime() != null, SysLine::getUpdateTime, sysLine.getUpdateTime())
                .eq(sysLine.getTemperature() != null, SysLine::getTemperature, sysLine.getTemperature())
                .orderByDesc(SysLine::getCreateTime);
        Page<SysLine> sysLinePage = sysLineService.page(page, queryWrapper);
        return Result.success(sysLinePage);
    }

    @GetMapping("/getSysLineIndex")
    public Result getSysLineIndex() {
        QueryWrapper<SysLine> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().orderByDesc(SysLine::getCreateTime).last("limit 3");
        List<SysLine> lineList = sysLineService.list(queryWrapper);
        return Result.success(lineList);
    }

    /**
     * 根据id获取旅游线路
     */


    /**
     * 保存旅游线路
     */


    /**
     * 编辑旅游线路
     */


    /**
     * 删除旅游线路
     */
    @GetMapping("removeSysLine")
    @Transactional(rollbackFor = Exception.class)
    public Result removeSysLine(@RequestParam("ids") String ids) {
        if (StringUtils.isNotBlank(ids)) {
            String[] asList = ids.split(",");
            for (String id : asList) {
                sysLineService.removeById(id);
                QueryWrapper<SysFavor> queryWrapper = new QueryWrapper<>();
                queryWrapper.lambda().eq(SysFavor::getLineId, id);
                sysFavorService.remove(queryWrapper);
            }
            return Result.success();
        } else {
            return Result.fail("旅游线路id不能为空！");
        }
    }

}
