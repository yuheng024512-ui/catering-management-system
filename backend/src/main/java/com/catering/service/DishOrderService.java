package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.DishOrder;

public interface DishOrderService extends IService<DishOrder> {
    IPage<DishOrder> getOrderPage(int page, int size, Long userId, Integer status);
    boolean updateStatus(Long id, Integer status);
}
