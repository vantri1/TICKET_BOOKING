package com.ticketbooking.modules.media.service;

import org.springframework.web.multipart.MultipartFile;

public interface StorageService {

    String uploadFile(MultipartFile file);

    void deleteFile(String fileKey);
}
