package com.company.travelbackend.utils.recommend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关联对象信息
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RelateDTO {

    /**
     * 用户id
     */
    private String userId;

    /**
     * 业务id
     */
    private String productId;

    /**
     * 关联指数
     */
    private Integer index;

}
