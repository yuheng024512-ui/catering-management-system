package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.BaseData;

import java.util.List;

public interface BaseDataService extends IService<BaseData> {
    IPage<BaseData> getBaseDataPage(int page, int size, String dataType);
    List<BaseData> getByDataType(String dataType);
}
