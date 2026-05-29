package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.Announcement;
import com.catering.entity.User;
import com.catering.mapper.AnnouncementMapper;
import com.catering.service.AnnouncementService;
import com.catering.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnouncementServiceImpl extends ServiceImpl<AnnouncementMapper, Announcement> implements AnnouncementService {

    private final UserService userService;

    @Override
    public IPage<Announcement> getAnnouncementPage(int page, int size, String title) {
        LambdaQueryWrapper<Announcement> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(title)) {
            wrapper.like(Announcement::getTitle, title);
        }
        wrapper.orderByDesc(Announcement::getCreateTime);

        IPage<Announcement> announcementPage = page(new Page<>(page, size), wrapper);

        List<Long> publisherIds = announcementPage.getRecords().stream()
                .map(Announcement::getPublisherId).distinct().collect(Collectors.toList());
        Map<Long, String> userMap = publisherIds.isEmpty() ? new java.util.HashMap<>() :
                userService.listByIds(publisherIds).stream()
                        .collect(Collectors.toMap(User::getId, User::getUsername));

        announcementPage.getRecords().forEach(announcement -> {
            announcement.setPublisherName(userMap.get(announcement.getPublisherId()));
        });

        return announcementPage;
    }
}
