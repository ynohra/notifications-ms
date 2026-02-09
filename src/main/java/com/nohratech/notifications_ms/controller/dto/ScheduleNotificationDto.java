package com.nohratech.notifications_ms.controller.dto;

import com.nohratech.notifications_ms.entity.Channel;
import com.nohratech.notifications_ms.entity.Notification;
import com.nohratech.notifications_ms.entity.Status;

import java.time.LocalDateTime;

public record ScheduleNotificationDto(LocalDateTime dateTime,
                                      String destination,
                                      String message,
                                      Channel.Values channel) {

    public Notification toNotification() {
        return new Notification(
                dateTime,
                destination,
                message,
                channel.toChannel(),
                Status.Values.PENDING.toStatus());
    }
}
