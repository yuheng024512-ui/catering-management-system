package com.catering.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("base_data")
public class BaseData {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String dataType;
    private String dataKey;
    private String dataValue;
    private Integer sortOrder;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
