package com.catering.controller;

import com.catering.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
public class FileUploadController {

    @Value("${upload.path:E:/catering-management-system/picture/}")
    private String uploadPath;

    @PostMapping("/image")
    public Result<?> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("请选择文件");
        }

        // 检查文件类型
        String originalName = file.getOriginalFilename();
        String suffix = "";
        if (originalName != null && originalName.contains(".")) {
            suffix = originalName.substring(originalName.lastIndexOf(".")).toLowerCase();
        }

        if (!suffix.matches("\\.(jpg|jpeg|png|gif|webp|bmp)$")) {
            return Result.error("只支持图片格式（jpg/jpeg/png/gif/webp/bmp）");
        }

        // 检查文件大小（限制10MB）
        if (file.getSize() > 10 * 1024 * 1024) {
            return Result.error("文件大小不能超过10MB");
        }

        // 生成唯一文件名
        String fileName = UUID.randomUUID().toString().replace("-", "") + suffix;

        // 确保目录存在
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 保存文件
        try {
            File dest = new File(uploadPath + fileName);
            file.transferTo(dest);
            // 返回可访问的URL
            String url = "/images/" + fileName;
            return Result.success("上传成功", url);
        } catch (IOException e) {
            return Result.error("上传失败：" + e.getMessage());
        }
    }
}
