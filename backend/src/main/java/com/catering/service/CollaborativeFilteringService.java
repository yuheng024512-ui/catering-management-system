package com.catering.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.catering.entity.Dish;
import com.catering.mapper.DishFavoriteMapper;
import com.catering.mapper.DishMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CollaborativeFilteringService {

    private final DishFavoriteMapper dishFavoriteMapper;
    private final DishMapper dishMapper;

    /**
     * 基于用户的协同过滤推荐算法
     *
     * 算法流程（用户正在查看菜品D）：
     * 1. 查询收藏了菜品D的所有用户 → 集合S
     * 2. 查询集合S中每个用户的其他收藏菜品
     * 3. 统计每个候选菜品被集合S中用户收藏的次数
     * 4. 排除当前菜品和当前用户已收藏的菜品
     * 5. 按收藏次数降序，返回Top N
     *
     * @param dishId 当前查看的菜品ID
     * @param currentUserId 当前用户ID
     * @param limit 返回数量限制
     * @return 推荐的菜品列表
     */
    public List<Dish> getRecommendations(Long dishId, Long currentUserId, int limit) {
        // Step 1: 获取收藏了当前菜品的用户ID列表
        List<Long> similarUserIds = dishFavoriteMapper.findUserIdsByDishId(dishId);

        if (similarUserIds.isEmpty()) {
            return getFallbackRecommendations(limit);
        }

        // Step 2: 查询这些用户的其他收藏菜品，统计共现次数
        List<Map<String, Object>> candidates = dishFavoriteMapper.findCoFavoritedDishes(
                similarUserIds,
                dishId,
                currentUserId != null ? currentUserId : 0L,
                limit
        );

        if (candidates.isEmpty()) {
            return getFallbackRecommendations(limit);
        }

        // Step 3: 提取菜品ID列表
        List<Long> recommendedDishIds = candidates.stream()
                .map(c -> ((Number) c.get("dishId")).longValue())
                .collect(Collectors.toList());

        // Step 4: 获取完整的菜品对象
        List<Dish> dishes = dishMapper.selectBatchIds(recommendedDishIds);

        // 按推荐顺序排序
        Map<Long, Dish> dishMap = dishes.stream()
                .collect(Collectors.toMap(Dish::getId, d -> d));

        return recommendedDishIds.stream()
                .map(dishMap::get)
                .filter(d -> d != null)
                .collect(Collectors.toList());
    }

    /**
     * 回退策略：返回按点击量排序的热门菜品
     */
    private List<Dish> getFallbackRecommendations(int limit) {
        LambdaQueryWrapper<Dish> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Dish::getOnShelf, 1)
               .orderByDesc(Dish::getClickCount)
               .last("LIMIT " + limit);
        return dishMapper.selectList(wrapper);
    }
}
