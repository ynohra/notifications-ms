package com.nohratech.notifications_ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NotificationsMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificationsMsApplication.class, args);
	}

}
