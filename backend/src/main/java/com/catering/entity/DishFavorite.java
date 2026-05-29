package com.catering.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("dish_favorite")
public class DishFavorite {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long dishId;
    private Long userId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(exist = false)
    private String dishName;
    @TableField(exist = false)
    private String dishImage;
    @TableField(exist = false)
    private BigDecimal price;
    @TableField(exist = false)
    private String userName;
}
