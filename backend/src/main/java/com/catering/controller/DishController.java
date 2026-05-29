package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.Dish;
import com.catering.service.CollaborativeFilteringService;
import com.catering.service.DishService;
import com.catering.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dishes")
@RequiredArgsConstructor
public class DishController {

    private final DishService dishService;
    private final CollaborativeFilteringService collaborativeFilteringService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) String dishNo,
                          @RequestParam(required = false) String dishName,
                          @RequestParam(required = false) Long typeId) {
        IPage<Dish> dishPage = dishService.getDishPage(page, size, dishNo, dishName, typeId);
        return Result.success(dishPage);
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        Dish dish = dishService.getById(id);
        if (dish != null) {
            dish.setClickCount(dish.getClickCount() + 1);
            dishService.updateById(dish);
        }
        return Result.success(dish);
    }

    @GetMapping("/recommend/{dishId}")
    public Result<?> getRecommendations(@PathVariable Long dishId,
                                        @RequestHeader(value = "Authorization", required = false) String authorization) {
        Long userId = null;
        if (authorization != null && !authorization.isEmpty()) {
            try {
                String token = authorization.replace("Bearer ", "");
                userId = jwtUtil.getUserIdFromToken(token);
            } catch (Exception e) {
                // 忽略token解析错误
            }
        }
        List<Dish> recommendations = collaborativeFilteringService.getRecommendations(dishId, userId, 5);
        return Result.success(recommendations);
    }

    @PostMapping
    public Result<?> add(@RequestBody Dish dish) {
        dishService.addDish(dish);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Dish dish) {
        dish.setId(id);
        dishService.updateDish(dish);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        dishService.removeById(id);
        return Result.success("删除成功");
    }

    @PutMapping("/{id}/status")
    public Result<?> updateStatus(@PathVariable Long id, @RequestParam Integer onShelf) {
        dishService.updateOnShelf(id, onShelf);
        return Result.success("状态更新成功");
    }
}
