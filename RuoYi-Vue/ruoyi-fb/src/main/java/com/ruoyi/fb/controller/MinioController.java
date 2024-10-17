package com.ruoyi.fb.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.fb.utils.MinioUtil;
import io.minio.ObjectWriteResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * @Description: MinioController
 * @Author: cjq
 * @Date: 2024-08-17
 */
@RestController
public class MinioController {
    @Resource
    private MinioUtil minioUtil;
    @Value("${minio.bucket-name}")
    private String bucketName;

    @PostMapping("/minio/uploadImg")
    public AjaxResult uploadImg(@RequestParam("file") MultipartFile file) {
        String filename = file.getOriginalFilename().split("\\.")[0];
        filename = filename + "-" + System.currentTimeMillis() + ".jpg";
        String contentType = file.getContentType();
        ObjectWriteResponse response = minioUtil.uploadFile(bucketName, file, filename, contentType);
        return AjaxResult.success(response.object());
    }

    @DeleteMapping("/minio/delImg")
    public AjaxResult delImg(@RequestParam("img") String img) {
        try {
            String objectName = img.split("/")[4];
            minioUtil.deleteObject(bucketName, objectName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return AjaxResult.success();
    }
}
