package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.ForumPost;

public interface ForumPostService extends IService<ForumPost> {
    IPage<ForumPost> getForumPostPage(int page, int size, String title);
}
