package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.SinglePage;

public interface SinglePageService extends IService<SinglePage> {
    IPage<SinglePage> getSinglePagePage(int page, int size, String title);
    SinglePage getByPageKey(String pageKey);
}
