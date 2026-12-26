package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 后台图片上传（仅管理员），上传后返回可访问的相对路径
 */
@RestController
@RequestMapping("/api/admin/upload")
public class AdminUploadController {

    @Autowired
    private UploadService uploadService;

    @PostMapping("/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        return Result.success(uploadService.saveImage(file));
    }
}
