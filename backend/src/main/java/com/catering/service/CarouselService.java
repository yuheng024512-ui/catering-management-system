package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.Carousel;

public interface CarouselService extends IService<Carousel> {
    IPage<Carousel> getCarouselPage(int page, int size);
}
