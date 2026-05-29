package com.catering.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.catering.entity.DishFavorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface DishFavoriteMapper extends BaseMapper<DishFavorite> {

    List<Long> findUserIdsByDishId(@Param("dishId") Long dishId);

    List<Map<String, Object>> findCoFavoritedDishes(
            @Param("userIds") List<Long> userIds,
            @Param("excludeDishId") Long excludeDishId,
            @Param("excludeUserId") Long excludeUserId,
            @Param("limit") int limit
    );
}
