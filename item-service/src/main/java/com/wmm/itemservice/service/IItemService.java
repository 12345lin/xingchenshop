package com.wmm.itemservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wmm.itemservice.domain.dto.ItemDTO;
import com.wmm.itemservice.domain.dto.OrderDetailDTO;
import com.wmm.itemservice.domain.po.Item;


import java.util.Collection;
import java.util.List;

/**
 * <p>
 * 商品表 服务类
 * </p>
 *
 * @author wmm
 * @since 2023-05-05
 */
public interface IItemService extends IService<Item> {

    void deductStock(List<OrderDetailDTO> items);

    List<ItemDTO> queryItemByIds(Collection<Long> ids);
}
