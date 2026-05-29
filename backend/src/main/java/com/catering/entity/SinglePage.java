package com.catering.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("single_page")
public class SinglePage {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String pageKey;
    private String title;
    private String content;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
