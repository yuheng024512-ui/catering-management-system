package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.ForumPost;
import com.catering.entity.User;
import com.catering.mapper.ForumPostMapper;
import com.catering.service.ForumPostService;
import com.catering.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ForumPostServiceImpl extends ServiceImpl<ForumPostMapper, ForumPost> implements ForumPostService {

    private final UserService userService;

    @Override
    public IPage<ForumPost> getForumPostPage(int page, int size, String title) {
        LambdaQueryWrapper<ForumPost> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(title)) {
            wrapper.like(ForumPost::getTitle, title);
        }
        wrapper.orderByDesc(ForumPost::getCreateTime);

        IPage<ForumPost> postPage = page(new Page<>(page, size), wrapper);

        List<Long> userIds = postPage.getRecords().stream()
                .map(ForumPost::getUserId).distinct().collect(Collectors.toList());
        Map<Long, String> userMap = userIds.isEmpty() ? new java.util.HashMap<>() :
                userService.listByIds(userIds).stream()
                        .collect(Collectors.toMap(User::getId, User::getUsername));

        postPage.getRecords().forEach(post -> {
            post.setUserName(userMap.get(post.getUserId()));
        });

        return postPage;
    }
}
