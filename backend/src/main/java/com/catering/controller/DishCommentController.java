package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.DishComment;
import com.catering.service.DishCommentService;
import com.catering.util.JwtUtil;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dish-comments")
@RequiredArgsConstructor
public class DishCommentController {

    private final DishCommentService dishCommentService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) Long dishId) {
        IPage<DishComment> commentPage = dishCommentService.getCommentPage(page, size, dishId);
        return Result.success(commentPage);
    }

    @PostMapping
    public Result<?> add(@RequestHeader("Authorization") String authorization,
                         @RequestBody CommentRequest request) {
        String token = authorization.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);

        DishComment comment = new DishComment();
        comment.setDishId(request.getDishId());
        comment.setUserId(userId);
        comment.setContent(request.getContent());
        comment.setRating(request.getRating() != null ? request.getRating() : 5);
        dishCommentService.save(comment);
        return Result.success("评价成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        dishCommentService.removeById(id);
        return Result.success("删除成功");
    }

    @Data
    public static class CommentRequest {
        private Long dishId;
        private String content;
        private Integer rating;
    }
}
