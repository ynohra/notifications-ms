package com.nohratech.notifications_ms.repository;

import com.nohratech.notifications_ms.entity.Notification;
import com.nohratech.notifications_ms.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByStatusInAndDateTimeBefore(List<Status> status, LocalDateTime dateTime);

}
