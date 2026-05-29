package com.catering.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("dish_comment")
public class DishComment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long dishId;
    private Long userId;
    private String content;
    private Integer rating;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(exist = false)
    private String dishName;
    @TableField(exist = false)
    private String userName;
}
