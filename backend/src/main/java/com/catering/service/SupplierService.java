package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.Supplier;

public interface SupplierService extends IService<Supplier> {
    IPage<Supplier> getSupplierPage(int page, int size, String supplierName);
}
