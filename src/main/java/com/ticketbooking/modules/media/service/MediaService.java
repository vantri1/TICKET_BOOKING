package com.ticketbooking.modules.media.service;

import com.ticketbooking.modules.media.dto.request.MediaCreationRequest;
import com.ticketbooking.modules.media.dto.response.MediaResponse;

public interface MediaService {
    MediaResponse upload(MediaCreationRequest request);

    void delete(String mediaId);
}
