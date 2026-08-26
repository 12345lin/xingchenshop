package com.wmm.tradeservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wmm.api.dto.OrderFormDTO;
import com.wmm.tradeservice.domain.po.Order;


/**
 * <p>
 *  服务类
 * </p>
 *
 * @author wmm
 * @since 2023-05-05
 */
public interface IOrderService extends IService<Order> {

    Long createOrder(OrderFormDTO orderFormDTO);

    void markOrderPaySuccess(Long orderId);
}
