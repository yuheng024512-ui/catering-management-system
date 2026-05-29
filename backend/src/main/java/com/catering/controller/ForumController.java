package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.ForumPost;
import com.catering.service.ForumPostService;
import com.catering.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/forum-posts")
@RequiredArgsConstructor
public class ForumController {

    private final ForumPostService forumPostService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) String title) {
        IPage<ForumPost> postPage = forumPostService.getForumPostPage(page, size, title);
        return Result.success(postPage);
    }

    @PostMapping
    public Result<?> add(@RequestBody ForumPost forumPost,
                         @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        forumPost.setUserId(userId);
        forumPost.setViewCount(0);
        forumPostService.save(forumPost);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody ForumPost forumPost) {
        forumPost.setId(id);
        forumPostService.updateById(forumPost);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        forumPostService.removeById(id);
        return Result.success("删除成功");
    }
}
