package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.Dish;
import com.catering.entity.DishOrder;
import com.catering.service.DishOrderService;
import com.catering.service.DishService;
import com.catering.service.UserService;
import com.catering.util.JwtUtil;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/dish-orders")
@RequiredArgsConstructor
public class DishOrderController {

    private final DishOrderService dishOrderService;
    private final DishService dishService;
    private final UserService userService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) Long userId,
                          @RequestParam(required = false) Integer status) {
        IPage<DishOrder> orderPage = dishOrderService.getOrderPage(page, size, userId, status);
        return Result.success(orderPage);
    }

    @PostMapping
    public Result<?> createOrder(@RequestHeader("Authorization") String authorization,
                                 @RequestBody OrderRequest request) {
        String token = authorization.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);

        Dish dish = dishService.getById(request.getDishId());
        if (dish == null) {
            return Result.error("菜品不存在");
        }
        if (dish.getOnShelf() == 0) {
            return Result.error("菜品已下架");
        }
        if (dish.getStock() < request.getQuantity()) {
            return Result.error("库存不足");
        }

        DishOrder order = new DishOrder();
        order.setOrderNo(UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setUserId(userId);
        order.setDishId(request.getDishId());
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(dish.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        order.setStatus(1);
        dishOrderService.save(order);

        dish.setStock(dish.getStock() - request.getQuantity());
        dishService.updateById(dish);

        userService.addPointsAndRecalculateLevel(userId);

        return Result.success("预定成功", order);
    }

    @PutMapping("/{id}/status")
    public Result<?> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        dishOrderService.updateStatus(id, status);
        return Result.success("状态更新成功");
    }

    @Data
    public static class OrderRequest {
        private Long dishId;
        private Integer quantity;
    }
}
