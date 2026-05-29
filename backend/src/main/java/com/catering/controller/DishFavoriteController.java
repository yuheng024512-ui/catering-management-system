package com.catering.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.DishFavorite;
import com.catering.service.DishFavoriteService;
import com.catering.util.JwtUtil;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dish-favorites")
@RequiredArgsConstructor
public class DishFavoriteController {

    private final DishFavoriteService dishFavoriteService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) Long userId) {
        IPage<DishFavorite> favoritePage = dishFavoriteService.getFavoritePage(page, size, userId);
        return Result.success(favoritePage);
    }

    @PostMapping
    public Result<?> add(@RequestHeader("Authorization") String authorization,
                         @RequestBody FavoriteRequest request) {
        String token = authorization.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);

        LambdaQueryWrapper<DishFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DishFavorite::getUserId, userId)
               .eq(DishFavorite::getDishId, request.getDishId());
        if (dishFavoriteService.count(wrapper) > 0) {
            return Result.error("已经收藏过了");
        }

        DishFavorite favorite = new DishFavorite();
        favorite.setUserId(userId);
        favorite.setDishId(request.getDishId());
        dishFavoriteService.save(favorite);
        return Result.success("收藏成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        dishFavoriteService.removeById(id);
        return Result.success("删除成功");
    }

    @Data
    public static class FavoriteRequest {
        private Long dishId;
    }
}
