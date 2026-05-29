package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.Dish;
import com.catering.entity.DishComment;
import com.catering.entity.User;
import com.catering.mapper.DishCommentMapper;
import com.catering.service.DishCommentService;
import com.catering.service.DishService;
import com.catering.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DishCommentServiceImpl extends ServiceImpl<DishCommentMapper, DishComment> implements DishCommentService {

    private final DishService dishService;
    private final UserService userService;

    @Override
    public IPage<DishComment> getCommentPage(int page, int size, Long dishId) {
        LambdaQueryWrapper<DishComment> wrapper = new LambdaQueryWrapper<>();
        if (dishId != null) {
            wrapper.eq(DishComment::getDishId, dishId);
        }
        wrapper.orderByDesc(DishComment::getCreateTime);

        IPage<DishComment> commentPage = page(new Page<>(page, size), wrapper);

        List<Long> dishIds = commentPage.getRecords().stream()
                .map(DishComment::getDishId).distinct().collect(Collectors.toList());
        List<Long> userIds = commentPage.getRecords().stream()
                .map(DishComment::getUserId).distinct().collect(Collectors.toList());

        Map<Long, String> dishMap = dishIds.isEmpty() ? new java.util.HashMap<>() :
                dishService.listByIds(dishIds).stream()
                        .collect(Collectors.toMap(Dish::getId, Dish::getDishName));
        Map<Long, String> userMap = userIds.isEmpty() ? new java.util.HashMap<>() :
                userService.listByIds(userIds).stream()
                        .collect(Collectors.toMap(User::getId, User::getUsername));

        commentPage.getRecords().forEach(comment -> {
            comment.setDishName(dishMap.get(comment.getDishId()));
            comment.setUserName(userMap.get(comment.getUserId()));
        });

        return commentPage;
    }
}
