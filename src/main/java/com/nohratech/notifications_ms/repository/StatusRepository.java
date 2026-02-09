package com.nohratech.notifications_ms.repository;

import com.nohratech.notifications_ms.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<Status, Long> {
}
