package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.DishComment;

public interface DishCommentService extends IService<DishComment> {
    IPage<DishComment> getCommentPage(int page, int size, Long dishId);
}
