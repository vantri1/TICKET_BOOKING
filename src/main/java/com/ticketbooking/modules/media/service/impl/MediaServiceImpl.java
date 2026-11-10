package com.ticketbooking.modules.media.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.media.config.R2Properties;
import com.ticketbooking.modules.media.dto.request.MediaCreationRequest;
import com.ticketbooking.modules.media.dto.response.MediaResponse;
import com.ticketbooking.modules.media.entity.Media;
import com.ticketbooking.modules.media.repository.MediaRepository;
import com.ticketbooking.modules.media.service.MediaService;
import com.ticketbooking.modules.media.service.StorageService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MediaServiceImpl implements MediaService {

    StorageService storageService;

    MediaRepository mediaRepository;

    R2Properties r2Properties;

    @Override
    public MediaResponse upload(MediaCreationRequest request) {
        MultipartFile file = request.getFile();
        String storedKey = storageService.uploadFile(file);
        // Rollback khi lỗi db, tránh rác storage r2
        try {
            Media media = Media.builder()
                    .originalName(file.getOriginalFilename())
                    .storedKey(storedKey)
                    .contentType(file.getContentType())
                    .size(file.getSize())
                    .build();
            Media savedMedia = mediaRepository.save(media);
            return MediaResponse.builder()
                    .id(savedMedia.getId())
                    .url(r2Properties.getPublicUrl() + "/" + savedMedia.getStoredKey())
                    .build();
        } catch (Exception e) {
            storageService.deleteFile(storedKey);
            throw e;
        }
    }

    @Override
    public void delete(String mediaId) {
        Media media = mediaRepository.findById(mediaId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEDIA_FILE_NOT_FOUND));
        mediaRepository.delete(media);
        storageService.deleteFile(media.getStoredKey());
    }
}
