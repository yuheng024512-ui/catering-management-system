package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.SinglePage;
import com.catering.service.SinglePageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/single-pages")
@RequiredArgsConstructor
public class SinglePageController {

    private final SinglePageService singlePageService;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) String title) {
        IPage<SinglePage> singlePagePage = singlePageService.getSinglePagePage(page, size, title);
        return Result.success(singlePagePage);
    }

    @GetMapping("/key/{pageKey}")
    public Result<?> getByKey(@PathVariable String pageKey) {
        SinglePage singlePage = singlePageService.getByPageKey(pageKey);
        return Result.success(singlePage);
    }

    @PostMapping
    public Result<?> add(@RequestBody SinglePage singlePage) {
        singlePageService.save(singlePage);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody SinglePage singlePage) {
        singlePage.setId(id);
        singlePageService.updateById(singlePage);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        singlePageService.removeById(id);
        return Result.success("删除成功");
    }
}
