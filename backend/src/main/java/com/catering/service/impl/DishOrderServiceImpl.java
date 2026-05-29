package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.Dish;
import com.catering.entity.DishOrder;
import com.catering.entity.User;
import com.catering.mapper.DishOrderMapper;
import com.catering.service.DishOrderService;
import com.catering.service.DishService;
import com.catering.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DishOrderServiceImpl extends ServiceImpl<DishOrderMapper, DishOrder> implements DishOrderService {

    private final DishService dishService;
    private final UserService userService;

    @Override
    public IPage<DishOrder> getOrderPage(int page, int size, Long userId, Integer status) {
        LambdaQueryWrapper<DishOrder> wrapper = new LambdaQueryWrapper<>();
        if (userId != null) {
            wrapper.eq(DishOrder::getUserId, userId);
        }
        if (status != null) {
            wrapper.eq(DishOrder::getStatus, status);
        }
        wrapper.orderByDesc(DishOrder::getCreateTime);

        IPage<DishOrder> orderPage = page(new Page<>(page, size), wrapper);

        List<Long> dishIds = orderPage.getRecords().stream()
                .map(DishOrder::getDishId).distinct().collect(Collectors.toList());
        List<Long> userIds = orderPage.getRecords().stream()
                .map(DishOrder::getUserId).distinct().collect(Collectors.toList());

        Map<Long, String> dishMap = dishIds.isEmpty() ? new java.util.HashMap<>() :
                dishService.listByIds(dishIds).stream()
                        .collect(Collectors.toMap(Dish::getId, Dish::getDishName));
        Map<Long, String> userMap = userIds.isEmpty() ? new java.util.HashMap<>() :
                userService.listByIds(userIds).stream()
                        .collect(Collectors.toMap(User::getId, User::getUsername));

        orderPage.getRecords().forEach(order -> {
            order.setDishName(dishMap.get(order.getDishId()));
            order.setUserName(userMap.get(order.getUserId()));
        });

        return orderPage;
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        DishOrder order = new DishOrder();
        order.setId(id);
        order.setStatus(status);
        return updateById(order);
    }
}
