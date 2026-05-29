package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.Dish;
import com.catering.entity.DishType;
import com.catering.mapper.DishMapper;
import com.catering.service.DishService;
import com.catering.service.DishTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish> implements DishService {

    private final DishTypeService dishTypeService;

    @Override
    public IPage<Dish> getDishPage(int page, int size, String dishNo, String dishName, Long typeId) {
        LambdaQueryWrapper<Dish> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dishNo)) {
            wrapper.like(Dish::getDishNo, dishNo);
        }
        if (StringUtils.hasText(dishName)) {
            wrapper.like(Dish::getDishName, dishName);
        }
        if (typeId != null) {
            wrapper.eq(Dish::getTypeId, typeId);
        }
        wrapper.orderByAsc(Dish::getDishNo);

        IPage<Dish> dishPage = page(new Page<>(page, size), wrapper);

        List<DishType> types = dishTypeService.list();
        Map<Long, String> typeMap = types.stream()
                .collect(Collectors.toMap(DishType::getId, DishType::getTypeName));

        dishPage.getRecords().forEach(dish -> {
            dish.setTypeName(typeMap.get(dish.getTypeId()));
        });

        return dishPage;
    }

    @Override
    public boolean addDish(Dish dish) {
        dish.setClickCount(0);
        return save(dish);
    }

    @Override
    public boolean updateDish(Dish dish) {
        return updateById(dish);
    }

    @Override
    public boolean updateOnShelf(Long id, Integer onShelf) {
        Dish dish = new Dish();
        dish.setId(id);
        dish.setOnShelf(onShelf);
        return updateById(dish);
    }
}
