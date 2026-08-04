package com.ticketbooking.modules.media.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ticketbooking.modules.media.entity.Media;

@Repository
public interface MediaRepository extends JpaRepository<Media, String> {

}
