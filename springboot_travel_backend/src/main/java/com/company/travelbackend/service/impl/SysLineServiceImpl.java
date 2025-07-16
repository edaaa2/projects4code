package com.company.travelbackend.service.impl;
import com.company.travelbackend.entity.SysLine;
import com.company.travelbackend.service.SysLineService;
import com.company.travelbackend.mapper.SysLineMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 旅游线路(SysLine)表服务实现类
 *
 * @author makejava
 * @since 2025-07-15 10:31:00
 */
@Service("sysLineService")
public class SysLineServiceImpl extends ServiceImpl<SysLineMapper, SysLine> implements SysLineService {

}
