package com.company.travelbackend.controller;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.api.ApiController;
import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.company.travelbackend.entity.SysComments;
import com.company.travelbackend.service.SysCommentsService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;

/**
 * 景点评论(SysComments)表控制层
 *
 * @author makejava
 * @since 2025-07-15 10:30:59
 */
@RestController
@RequestMapping("sysComments")
public class SysCommentsController extends ApiController {
    /**
     * 服务对象
     */
    @Resource
    private SysCommentsService sysCommentsService;

    /**
     * 分页查询所有数据
     *
     * @param page 分页对象
     * @param sysComments 查询实体
     * @return 所有数据
     */
    @GetMapping
    public R selectAll(Page<SysComments> page, SysComments sysComments) {
        return success(this.sysCommentsService.page(page, new QueryWrapper<>(sysComments)));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public R selectOne(@PathVariable Serializable id) {
        return success(this.sysCommentsService.getById(id));
    }

    /**
     * 新增数据
     *
     * @param sysComments 实体对象
     * @return 新增结果
     */
    @PostMapping
    public R insert(@RequestBody SysComments sysComments) {
        return success(this.sysCommentsService.save(sysComments));
    }

    /**
     * 修改数据
     *
     * @param sysComments 实体对象
     * @return 修改结果
     */
    @PutMapping
    public R update(@RequestBody SysComments sysComments) {
        return success(this.sysCommentsService.updateById(sysComments));
    }

    /**
     * 删除数据
     *
     * @param idList 主键结合
     * @return 删除结果
     */
    @DeleteMapping
    public R delete(@RequestParam("idList") List<Long> idList) {
        return success(this.sysCommentsService.removeByIds(idList));
    }
}
