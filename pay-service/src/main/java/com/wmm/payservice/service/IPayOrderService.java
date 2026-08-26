package com.wmm.payservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wmm.payservice.domain.dto.PayApplyDTO;
import com.wmm.payservice.domain.dto.PayOrderFormDTO;
import com.wmm.payservice.domain.po.PayOrder;


/**
 * <p>
 * 支付订单 服务类
 * </p>
 *
 * @author wmm
 * @since 2023-05-16
 */
public interface IPayOrderService extends IService<PayOrder> {

    String applyPayOrder(PayApplyDTO applyDTO);

    void tryPayOrderByBalance(PayOrderFormDTO payOrderFormDTO);
}
