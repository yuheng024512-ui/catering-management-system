package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.Announcement;
import com.catering.service.AnnouncementService;
import com.catering.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) String title) {
        IPage<Announcement> announcementPage = announcementService.getAnnouncementPage(page, size, title);
        return Result.success(announcementPage);
    }

    @PostMapping
    public Result<?> add(@RequestBody Announcement announcement,
                         @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        announcement.setPublisherId(userId);
        announcementService.save(announcement);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Announcement announcement) {
        announcement.setId(id);
        announcementService.updateById(announcement);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        announcementService.removeById(id);
        return Result.success("删除成功");
    }
}
