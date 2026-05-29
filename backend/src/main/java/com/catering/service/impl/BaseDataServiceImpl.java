package com.catering.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.BaseData;
import com.catering.mapper.BaseDataMapper;
import com.catering.service.BaseDataService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class BaseDataServiceImpl extends ServiceImpl<BaseDataMapper, BaseData> implements BaseDataService {

    @Override
    public IPage<BaseData> getBaseDataPage(int page, int size, String dataType) {
        LambdaQueryWrapper<BaseData> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dataType)) {
            wrapper.eq(BaseData::getDataType, dataType);
        }
        wrapper.orderByAsc(BaseData::getSortOrder);
        return page(new Page<>(page, size), wrapper);
    }

    @Override
    public List<BaseData> getByDataType(String dataType) {
        return list(new LambdaQueryWrapper<BaseData>()
                .eq(BaseData::getDataType, dataType)
                .eq(BaseData::getStatus, 1)
                .orderByAsc(BaseData::getSortOrder));
    }
}
