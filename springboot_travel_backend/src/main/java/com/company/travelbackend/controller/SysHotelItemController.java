package com.company.travelbackend.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.Result;
import com.company.travelbackend.entity.SysHotelItem;
import com.company.travelbackend.entity.SysHotelOrder;
import com.company.travelbackend.service.SysHotelItemService;
import com.company.travelbackend.service.SysHotelOrderService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 房型Controller
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Controller
@ResponseBody
@RequestMapping("item")
public class SysHotelItemController {

    @Resource
    private SysHotelItemService sysHotelItemService;
    @Resource
    private SysHotelOrderService sysHotelOrderService;

    /**
     * 分页获取房型
     */
    @PostMapping("getSysHotelItemPage")
    public Result getSysHotelItemPage(@RequestBody SysHotelItem sysHotelItem) {
        Page<SysHotelItem> page = new Page<>(sysHotelItem.getPageNumber(), sysHotelItem.getPageSize());
        QueryWrapper<SysHotelItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(sysHotelItem.getHotelId()), SysHotelItem::getHotelId, sysHotelItem.getHotelId())
                .like(StringUtils.isNotBlank(sysHotelItem.getName()), SysHotelItem::getName, sysHotelItem.getName());
        Page<SysHotelItem> sysHotelItemPage = sysHotelItemService.page(page, queryWrapper);
        return Result.success(sysHotelItemPage);
    }

    @GetMapping("getSysHotelItemList")
    public Result getSysHotelItemList(@RequestParam("id") String id) {
        QueryWrapper<SysHotelItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysHotelItem::getHotelId, id);
        List<SysHotelItem> itemList = sysHotelItemService.list(queryWrapper);
        return Result.success(itemList);
    }

    /**
     * 根据id获取房型
     */


    /**
     * 保存房型
     */


    /**
     * 编辑房型
     */


    /**
     * 删除房型
     */
    @GetMapping("removeSysHotelItem")
    @Transactional(rollbackFor = Exception.class)
    public Result removeSysHotelItem(@RequestParam("ids") String ids) {
        if (StringUtils.isNotBlank(ids)) {
            String[] asList = ids.split(",");
            for (String id : asList) {
                sysHotelItemService.removeById(id);
                QueryWrapper<SysHotelOrder> queryWrapper = new QueryWrapper<>();
                queryWrapper.lambda().eq(SysHotelOrder::getItemId, id);
                sysHotelOrderService.remove(queryWrapper);
            }
            return Result.success();
        } else {
            return Result.fail("房型id不能为空！");
        }
    }

}
