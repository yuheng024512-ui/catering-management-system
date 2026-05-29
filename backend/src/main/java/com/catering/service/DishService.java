package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.Dish;

public interface DishService extends IService<Dish> {
    IPage<Dish> getDishPage(int page, int size, String dishNo, String dishName, Long typeId);
    boolean addDish(Dish dish);
    boolean updateDish(Dish dish);
    boolean updateOnShelf(Long id, Integer onShelf);
}
