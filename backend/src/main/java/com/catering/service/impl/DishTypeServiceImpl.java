package com.catering.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.catering.entity.DishType;
import com.catering.mapper.DishTypeMapper;
import com.catering.service.DishTypeService;
import org.springframework.stereotype.Service;

@Service
public class DishTypeServiceImpl extends ServiceImpl<DishTypeMapper, DishType> implements DishTypeService {
}
