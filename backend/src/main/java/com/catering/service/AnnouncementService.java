package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.Announcement;

public interface AnnouncementService extends IService<Announcement> {
    IPage<Announcement> getAnnouncementPage(int page, int size, String title);
}
