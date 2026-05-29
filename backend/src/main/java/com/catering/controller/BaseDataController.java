package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.BaseData;
import com.catering.service.BaseDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/base-data")
@RequiredArgsConstructor
public class BaseDataController {

    private final BaseDataService baseDataService;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) String dataType) {
        IPage<BaseData> baseDataPage = baseDataService.getBaseDataPage(page, size, dataType);
        return Result.success(baseDataPage);
    }

    @GetMapping("/type/{dataType}")
    public Result<?> getByType(@PathVariable String dataType) {
        List<BaseData> list = baseDataService.getByDataType(dataType);
        return Result.success(list);
    }

    @PostMapping
    public Result<?> add(@RequestBody BaseData baseData) {
        baseDataService.save(baseData);
        return Result.success("添加成功");
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody BaseData baseData) {
        baseData.setId(id);
        baseDataService.updateById(baseData);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        baseDataService.removeById(id);
        return Result.success("删除成功");
    }
}
