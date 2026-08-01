package com.ticketbooking.modules.media.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.media.service.StorageService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequestMapping("/media")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MediaController {
    StorageService storageService;

    @PostMapping("/upload-test")
    public ApiResponse<String> uploadTest(@RequestParam("file") MultipartFile file) {
        String url = storageService.uploadFile(file);
        return ApiResponse.<String>builder()
                .result(url)
                .build();
    }
}
