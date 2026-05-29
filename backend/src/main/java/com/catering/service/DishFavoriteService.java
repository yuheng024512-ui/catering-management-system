package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.DishFavorite;

public interface DishFavoriteService extends IService<DishFavorite> {
    IPage<DishFavorite> getFavoritePage(int page, int size, Long userId);
}
