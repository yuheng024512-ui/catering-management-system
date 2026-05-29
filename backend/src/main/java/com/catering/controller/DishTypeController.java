package com.catering.controller;

import com.catering.common.Result;
import com.catering.entity.DishType;
import com.catering.service.DishTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dish-types")
@RequiredArgsConstructor
public class DishTypeController {

    private final DishTypeService dishTypeService;

    @GetMapping
    public Result<?> list() {
        List<DishType> types = dishTypeService.list();
        return Result.success(types);
    }

    @PostMapping
    public Result<?> add(@RequestBody DishType dishType) {
        dishTypeService.save(dishType);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody DishType dishType) {
        dishType.setId(id);
        dishTypeService.updateById(dishType);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        dishTypeService.removeById(id);
        return Result.success("删除成功");
    }
}
