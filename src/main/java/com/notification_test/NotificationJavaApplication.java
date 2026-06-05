package com.notification_test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.notification_test.config.notificationConfig;
@SpringBootApplication
public class NotificationJavaApplication {

	public static void main(String[] args) {
		notificationConfig.initialize();
		SpringApplication.run(NotificationJavaApplication.class, args);
	}

}
