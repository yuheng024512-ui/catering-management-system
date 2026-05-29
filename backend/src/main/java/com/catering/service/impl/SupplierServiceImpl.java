package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.Supplier;
import com.catering.mapper.SupplierMapper;
import com.catering.service.SupplierService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements SupplierService {

    @Override
    public IPage<Supplier> getSupplierPage(int page, int size, String supplierName) {
        LambdaQueryWrapper<Supplier> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(supplierName)) {
            wrapper.like(Supplier::getSupplierName, supplierName);
        }
        wrapper.orderByDesc(Supplier::getCreateTime);
        return page(new Page<>(page, size), wrapper);
    }
}
