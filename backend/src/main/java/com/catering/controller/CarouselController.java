package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.Carousel;
import com.catering.service.CarouselService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carousels")
@RequiredArgsConstructor
public class CarouselController {

    private final CarouselService carouselService;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size) {
        IPage<Carousel> carouselPage = carouselService.getCarouselPage(page, size);
        return Result.success(carouselPage);
    }

    @PostMapping
    public Result<?> add(@RequestBody Carousel carousel) {
        carouselService.save(carousel);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Carousel carousel) {
        carousel.setId(id);
        carouselService.updateById(carousel);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        carouselService.removeById(id);
        return Result.success("删除成功");
    }
}
