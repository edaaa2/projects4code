package com.company.travelbackend.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.Result;
import com.company.travelbackend.entity.SysHotel;
import com.company.travelbackend.entity.SysHotelItem;
import com.company.travelbackend.entity.SysHotelOrder;
import com.company.travelbackend.service.SysAttractionsService;
import com.company.travelbackend.service.SysHotelItemService;
import com.company.travelbackend.service.SysHotelOrderService;
import com.company.travelbackend.service.SysHotelService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 酒店Controller
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Controller
@ResponseBody
@RequestMapping("hotel")
public class SysHotelController {

    @Resource
    private SysHotelService sysHotelService;
    @Resource
    private SysAttractionsService sysAttractionsService;
    @Resource
    private SysHotelItemService sysHotelItemService;
    @Resource
    private SysHotelOrderService sysHotelOrderService;

    /**
     * 分页获取酒店
     */
    @PostMapping("getSysHotelPage")
    public Result getSysHotelPage(@RequestBody SysHotel sysHotel) {
        Page<SysHotel> page = new Page<>(sysHotel.getPageNumber(), sysHotel.getPageSize());
        QueryWrapper<SysHotel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(sysHotel.getAttractions()), SysHotel::getAttractions, sysHotel.getAttractions())
                .eq(sysHotel.getState() != null, SysHotel::getState, sysHotel.getState())
                .like(StringUtils.isNotBlank(sysHotel.getName()), SysHotel::getName, sysHotel.getName())
                .orderByDesc(SysHotel::getCreateTime);
        Page<SysHotel> sysHotelPage = sysHotelService.page(page, queryWrapper);
        return Result.success(sysHotelPage);
    }

    /**
     * 根据id获取酒店
     */


    /**
     * 保存酒店
     */


    /**
     * 编辑酒店
     */


    /**
     * 删除酒店
     */
    @GetMapping("removeSysHotel")
    @Transactional(rollbackFor = Exception.class)
    public Result removeSysHotel(@RequestParam("ids") String ids) {
        if (StringUtils.isNotBlank(ids)) {
            String[] asList = ids.split(",");
            for (String id : asList) {
                sysHotelService.removeById(id);
                QueryWrapper<SysHotelItem> queryWrapper = new QueryWrapper<>();
                queryWrapper.lambda().eq(SysHotelItem::getHotelId, id);
                sysHotelItemService.remove(queryWrapper);
                QueryWrapper<SysHotelOrder> wrapper = new QueryWrapper<>();
                wrapper.lambda().eq(SysHotelOrder::getHotelId, id);
                sysHotelOrderService.remove(wrapper);
            }
            return Result.success();
        } else {
            return Result.fail("酒店id不能为空！");
        }
    }

}
