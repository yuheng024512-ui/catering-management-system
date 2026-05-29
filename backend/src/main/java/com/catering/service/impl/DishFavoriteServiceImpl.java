package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.Dish;
import com.catering.entity.DishFavorite;
import com.catering.entity.User;
import com.catering.mapper.DishFavoriteMapper;
import com.catering.service.DishFavoriteService;
import com.catering.service.DishService;
import com.catering.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DishFavoriteServiceImpl extends ServiceImpl<DishFavoriteMapper, DishFavorite> implements DishFavoriteService {

    private final DishService dishService;
    private final UserService userService;

    @Override
    public IPage<DishFavorite> getFavoritePage(int page, int size, Long userId) {
        LambdaQueryWrapper<DishFavorite> wrapper = new LambdaQueryWrapper<>();
        if (userId != null) {
            wrapper.eq(DishFavorite::getUserId, userId);
        }
        wrapper.orderByDesc(DishFavorite::getCreateTime);

        IPage<DishFavorite> favoritePage = page(new Page<>(page, size), wrapper);

        List<Long> dishIds = favoritePage.getRecords().stream()
                .map(DishFavorite::getDishId).distinct().collect(Collectors.toList());
        List<Long> userIds = favoritePage.getRecords().stream()
                .map(DishFavorite::getUserId).distinct().collect(Collectors.toList());

        Map<Long, Dish> dishInfoMap = dishIds.isEmpty() ? new java.util.HashMap<>() :
                dishService.listByIds(dishIds).stream()
                        .collect(Collectors.toMap(Dish::getId, d -> d));
        Map<Long, String> userMap = userIds.isEmpty() ? new java.util.HashMap<>() :
                userService.listByIds(userIds).stream()
                        .collect(Collectors.toMap(User::getId, User::getUsername));

        favoritePage.getRecords().forEach(favorite -> {
            Dish dish = dishInfoMap.get(favorite.getDishId());
            if (dish != null) {
                favorite.setDishName(dish.getDishName());
                favorite.setDishImage(dish.getDishImage());
                favorite.setPrice(dish.getPrice());
            }
            favorite.setUserName(userMap.get(favorite.getUserId()));
        });

        return favoritePage;
    }
}
