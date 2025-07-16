package com.company.travelbackend.utils.recommend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 推荐业务对象
 * @author William
 * @date 2025/6/23 22:44
 * @Description:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private String productId;

    private String productName;

    private Float productPrice;

}
