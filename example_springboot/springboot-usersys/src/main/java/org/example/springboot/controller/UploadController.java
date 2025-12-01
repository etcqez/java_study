package org.example.springboot.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springboot.utils.WebUtils;
import org.springframework.stereotype.Controller;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
@Slf4j
public class UploadController {

    @GetMapping("/upload.html")
    public String uploadPage() {

        return "upload";
    }

    @PostMapping("/upload")
    @ResponseBody
    public String upload(@RequestParam("name") String name, @RequestParam("header") MultipartFile header, @RequestParam("photos") MultipartFile[] photos) throws IOException {

        log.info("上传的信息 name = {} header = {} photos = {}", name, header.getSize(), photos.length);

        //得到类路径
        String path = ResourceUtils.getURL("classpath:").getPath();
        System.out.println("path = " + path);

        //创建目录，如果目录不存在
        File file = new File(path + WebUtils.getUploadFileDirectory());
        if (!file.exists()) {
            file.mkdirs();
        }

        //保存文件到动态创建的目录
        if (!header.isEmpty()) {
            //获取上传文件的名字
            String originalFilename = header.getOriginalFilename();
            String fileName = UUID.randomUUID().toString() + "_" + System.currentTimeMillis() + "_" + originalFilename;
//            header.transferTo(new File("/Users/f/test/" + originalFilename));
            header.transferTo(new File(file.getAbsolutePath() + "/" + fileName));
        }
        if (photos.length > 0) {
            for (MultipartFile photo : photos) {
                if (!photo.isEmpty()) {
                    String originalFilename = photo.getOriginalFilename();
                    String fileName = UUID.randomUUID().toString() + "_" + System.currentTimeMillis() + "_" + originalFilename;
                    photo.transferTo(new File(file.getAbsolutePath() + "/" + fileName));
                }
            }
        }
        return "文件上传成功";
    }
}
