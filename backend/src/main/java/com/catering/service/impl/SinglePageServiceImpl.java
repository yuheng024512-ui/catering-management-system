package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.SinglePage;
import com.catering.mapper.SinglePageMapper;
import com.catering.service.SinglePageService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class SinglePageServiceImpl extends ServiceImpl<SinglePageMapper, SinglePage> implements SinglePageService {

    @Override
    public IPage<SinglePage> getSinglePagePage(int page, int size, String title) {
        LambdaQueryWrapper<SinglePage> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(title)) {
            wrapper.like(SinglePage::getTitle, title);
        }
        wrapper.orderByDesc(SinglePage::getUpdateTime);
        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public SinglePage getByPageKey(String pageKey) {
        return getOne(new LambdaQueryWrapper<SinglePage>().eq(SinglePage::getPageKey, pageKey));
    }
}
