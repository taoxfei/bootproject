package com.tao.bootproject.controller;

import com.tao.bootproject.dao.VideoDao;
import com.tao.bootproject.dao.entity.Video;
import com.tao.bootproject.service.VideoService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
@Controller
@RequestMapping("/")
public class VideoController implements WebMvcConfigurer {

    @Value("${video.upload-dir}")
    private String uploadDir;

    @Value("${video.local-path}")
    private String localVideoPath;

    @Autowired
    private VideoService videoService;

    // 配置静态资源映射
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/local-video/**")
                .addResourceLocations("file:" + localVideoPath + "/");
    }

    // --- 1. 首页与列表 ---
    @GetMapping
    public String index(Model model) {
        // 调用 Mapper 查询数据库
        model.addAttribute("videos", videoService.queryAll());
        return "index";
    }

    // --- 2. 上传接口 ---
    @PostMapping("/upload")
    public String uploadVideo(@RequestParam("file") MultipartFile file,
                              @RequestParam("title") String title,
                              Model model) throws IOException {
        if (file.isEmpty()) {
            return "redirect:/?error=文件为空";
        }

        // 1. 保存文件到本地磁盘
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path path = Paths.get(uploadDir + fileName);
        file.transferTo(path.toFile());
        log.info("文件物理保存成功: {}", path);

        // 2. 封装实体对象
        Video video = new Video();
        video.setTitle(title);
        video.setFileName(fileName);
        video.setSize(file.getSize());
        video.setUrl("/local-video/" + fileName);

        // 3. 调用 Mapper 存入数据库
        videoService.insert(video);
        log.info("视频信息已存入数据库，ID: {}", video.getId());
        return "redirect:/";
    }

    // --- 3. 视频流播放接口 ---
    @GetMapping("/video/play/{fileName}")
    public ResponseEntity<ResourceRegion> playVideo(@PathVariable String fileName,
                                                    HttpServletRequest request) throws IOException {
        Path filePath = Paths.get(uploadDir + fileName);
        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }

        UrlResource resource = new UrlResource(filePath.toUri());

        String contentType = Files.probeContentType(filePath);
        if (contentType == null) contentType = "application/octet-stream";

        // 处理 Range 请求 (支持拖拽)
        long fileSize = Files.size(filePath);
        long start = 0;
        long end = fileSize - 1;

        String rangeHeader = request.getHeader("Range");
        if (rangeHeader != null && rangeHeader.startsWith("bytes=")) {
            String[] ranges = rangeHeader.substring(6).split("-");
            if (ranges.length > 0) {
                start = Long.parseLong(ranges[0]);
                if (ranges.length > 1 && !ranges[1].isEmpty()) {
                    end = Long.parseLong(ranges[1]);
                }
            }
        }

        long contentLength = end - start + 1;
        ResourceRegion region = new ResourceRegion(resource, start, contentLength);

        return ResponseEntity.ok()
                .contentLength(contentLength)
                .contentType(MediaType.parseMediaType(contentType))
                .header("Content-Range", "bytes " + start + "-" + end + "/" + fileSize)
                .header("Accept-Ranges", "bytes")
                .body(region);
    }

}