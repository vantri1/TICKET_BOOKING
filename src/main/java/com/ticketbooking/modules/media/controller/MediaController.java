package com.ticketbooking.modules.media.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.media.dto.request.MediaCreationRequest;
import com.ticketbooking.modules.media.dto.response.MediaResponse;
import com.ticketbooking.modules.media.service.MediaService;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequestMapping("/media")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MediaController {

    MediaService mediaService;

    @PostMapping("/upload")
    public ApiResponse<MediaResponse> upload(@Valid @ModelAttribute MediaCreationRequest request) {
        return ApiResponse.<MediaResponse>builder()
                .result(mediaService.upload(request))
                .build();
    }

    @DeleteMapping("/{mediaId}")
    public ApiResponse<Void> delete(@PathVariable String mediaId) {
        mediaService.delete(mediaId);
        return ApiResponse.<Void>builder().build();
    }
}
