package com.company.travelbackend.controller;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.api.ApiController;
import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.SysAttractions;
import com.company.travelbackend.service.SysAttractionsService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

/**
 * 景点(SysAttractions)表控制层
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@RestController
@RequestMapping("sysAttractions")
public class SysAttractionsController extends ApiController {
    /**
     * 服务对象
     */
    @Resource
    private SysAttractionsService sysAttractionsService;

    /**
     * 分页查询所有数据
     *
     * @param page 分页对象
     * @param sysAttractions 查询实体
     * @return 所有数据
     */
    @GetMapping
    public R selectAll(Page<SysAttractions> page, SysAttractions sysAttractions) {
        return success(this.sysAttractionsService.page(page, new QueryWrapper<>(sysAttractions)));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public R selectOne(@PathVariable Serializable id) {
        return success(this.sysAttractionsService.getById(id));
    }

    /**
     * 新增数据
     *
     * @param sysAttractions 实体对象
     * @return 新增结果
     */
    @PostMapping
    public R insert(@RequestBody SysAttractions sysAttractions) {
        return success(this.sysAttractionsService.save(sysAttractions));
    }

    /**
     * 修改数据
     *
     * @param sysAttractions 实体对象
     * @return 修改结果
     */
    @PutMapping
    public R update(@RequestBody SysAttractions sysAttractions) {
        return success(this.sysAttractionsService.updateById(sysAttractions));
    }

    /**
     * 删除数据
     *
     * @param idList 主键结合
     * @return 删除结果
     */
    @DeleteMapping
    public R delete(@RequestParam("idList") List<Long> idList) {
        return success(this.sysAttractionsService.removeByIds(idList));
    }
}
