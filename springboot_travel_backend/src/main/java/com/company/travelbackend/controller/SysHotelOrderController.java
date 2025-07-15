package com.company.travelbackend.controller;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.api.ApiController;
import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.SysHotelOrder;
import com.company.travelbackend.service.SysHotelOrderService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

/**
 * 酒店预约(SysHotelOrder)表控制层
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@RestController
@RequestMapping("sysHotelOrder")
public class SysHotelOrderController extends ApiController {
    /**
     * 服务对象
     */
    @Resource
    private SysHotelOrderService sysHotelOrderService;

    /**
     * 分页查询所有数据
     *
     * @param page 分页对象
     * @param sysHotelOrder 查询实体
     * @return 所有数据
     */
    @GetMapping
    public R selectAll(Page<SysHotelOrder> page, SysHotelOrder sysHotelOrder) {
        return success(this.sysHotelOrderService.page(page, new QueryWrapper<>(sysHotelOrder)));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public R selectOne(@PathVariable Serializable id) {
        return success(this.sysHotelOrderService.getById(id));
    }

    /**
     * 新增数据
     *
     * @param sysHotelOrder 实体对象
     * @return 新增结果
     */
    @PostMapping
    public R insert(@RequestBody SysHotelOrder sysHotelOrder) {
        return success(this.sysHotelOrderService.save(sysHotelOrder));
    }

    /**
     * 修改数据
     *
     * @param sysHotelOrder 实体对象
     * @return 修改结果
     */
    @PutMapping
    public R update(@RequestBody SysHotelOrder sysHotelOrder) {
        return success(this.sysHotelOrderService.updateById(sysHotelOrder));
    }

    /**
     * 删除数据
     *
     * @param idList 主键结合
     * @return 删除结果
     */
    @DeleteMapping
    public R delete(@RequestParam("idList") List<Long> idList) {
        return success(this.sysHotelOrderService.removeByIds(idList));
    }
}
