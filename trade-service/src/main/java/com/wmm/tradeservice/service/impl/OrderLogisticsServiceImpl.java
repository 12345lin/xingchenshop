package com.wmm.tradeservice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.wmm.tradeservice.domain.po.OrderLogistics;
import com.wmm.tradeservice.mapper.OrderLogisticsMapper;
import com.wmm.tradeservice.service.IOrderLogisticsService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author wmm
 * @since 2023-05-05
 */
@Service
public class OrderLogisticsServiceImpl extends ServiceImpl<OrderLogisticsMapper, OrderLogistics> implements IOrderLogisticsService {

}
