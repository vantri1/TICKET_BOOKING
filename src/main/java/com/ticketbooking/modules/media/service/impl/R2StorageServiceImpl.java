package com.ticketbooking.modules.media.service.impl;

import java.io.File;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.media.config.R2Properties;
import com.ticketbooking.modules.media.service.StorageService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class R2StorageServiceImpl implements StorageService {

    S3Client s3Client;
    R2Properties r2Properties;

    private static final List<String> ALLOWED_CONTENT_TYPES = List.of(
            "image/jpeg", "image/png", "image/webp", "video/mp4");

    @Override
    public String uploadFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException(ErrorCode.CLOUDFLARE_R2_UPLOAD_FILE_IS_EMPTY);
        }

        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_CONTENT_TYPES.contains(contentType)) {
            throw new BusinessException(ErrorCode.CLOUDFLARE_R2_UPLOAD_FILE_INVALID_CONTENT_TYPE);
        }

        File tempFile = null;

        try {
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf("."))
                    : "";
            String fileKey = UUID.randomUUID().toString() + extension;

            tempFile = File.createTempFile("upload-", extension);
            file.transferTo(tempFile);

            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(r2Properties.getBucketName())
                    .key(fileKey)
                    .contentType(file.getContentType())
                    .build();
            s3Client.putObject(request, RequestBody.fromFile(tempFile));
            return r2Properties.getPublicUrl() + "/" + fileKey;
        } catch (Exception e) {
            log.error("Error while uploading file to Cloudflare R2: {}", e.getMessage());
            throw new BusinessException(ErrorCode.CLOUDFLARE_R2_UPLOAD_FILE_FAILED);
        } finally {
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }

    @Override
    public void deleteFile(String fileKey) {
        if (fileKey == null || fileKey.trim().isEmpty()) {
            return;
        }

        try {
            DeleteObjectRequest request = DeleteObjectRequest.builder()
                    .bucket(r2Properties.getBucketName())
                    .key(fileKey)
                    .build();
            s3Client.deleteObject(request);
        } catch (Exception e) {
            log.error("Error while deleting file from Cloudflare R2: {}", e.getMessage());
            throw new BusinessException(ErrorCode.CLOUDFLARE_R2_DELETE_FILE_FAILED);
        }
    }

}
