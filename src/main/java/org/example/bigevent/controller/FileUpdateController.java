package org.example.bigevent.controller;

import org.example.bigevent.pojo.Result;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
public class FileUpdateController {
    @PutMapping("/upload")
    public Result<String> upload(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String filename = UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf('.'));
        file.transferTo(new File("D:\\develop\\javacode\\Spring\\big-event\\files\\" + filename));
        return Result.success(filename);
    }
}
