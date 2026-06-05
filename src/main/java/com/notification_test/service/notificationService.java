package com.notification_test.service;
import com.google.firebase.messaging.*;
import org.springframework.stereotype.Service;

@Service
public class notificationService {

public String sendNotification(String token, String title, String body) {
	try {
		Message message = Message.builder()
								  .setToken(token)
								  .setNotification(Notification.builder()
														   .setTitle(title)
														   .setBody(body)
														   .build())
								  .putData("type", "ImproPay") // optional
								  .build();
		
		return FirebaseMessaging.getInstance().send(message);
		
	} catch (Exception e) {
		e.printStackTrace();
		return "Error: " + e.getMessage();
	}
}
}