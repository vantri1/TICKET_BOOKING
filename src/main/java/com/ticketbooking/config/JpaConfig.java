package com.ticketbooking.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
/*
 * @EnableJpaAuditing bật tính năng auditing cho toàn bộ project.
 * Nếu không có @EnableJpaAuditing thì Spring sẽ không kích hoạt
 * AuditingEntityListener
 */
@EnableJpaAuditing
public class JpaConfig {

}
