package com.notification_test.controller;
import com.notification_test.service.notificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/notification")
public class notificationController {

@Autowired
private notificationService fcmService;

@PostMapping("/send")
public ResponseEntity<Map<String, Object>> sendNotification(
		@RequestParam String token,
		@RequestParam String title,
		@RequestParam String body) {
	Map<String, Object> response = new HashMap<>();
	try {
		if (token == null || token.length() < 20) {
			Map<String, Object> error = new HashMap<>();
			response.put("status", false);
			response.put("message", "Invalid FCM token");
			return ResponseEntity.badRequest().body(response);
		};
		String result = fcmService.sendNotification(token, title, body);
		if(result.contains(("Error"))){
			response.put("status", false);
			response.put("message", result);
		}else if(result.contains(("projects/forex-debcc/messages"))){
			response.put("status", true);
			response.put("message", "Notification sent successfully.");
		}else{
			response.put("status", true);
			response.put("message", result);
		};
		return ResponseEntity.ok(response);
		
	}catch (Exception e) {
		
		Map<String, Object> error = new HashMap<>();
		
		String errorMessage = e.getMessage();
		
		if (errorMessage.contains("UNREGISTERED")) {
			error.put("code", "UNREGISTERED");
			error.put("description", "FCM token is invalid or expired");
			
			// 👉 IMPORTANT: remove token from DB
			// tokenService.delete(token);
			
		} else if (errorMessage.contains("Requested entity was not found")) {
			error.put("code", "NOT_FOUND");
			error.put("description", "Requested entity was not found");
		} else {
			error.put("code", "FCM_ERROR");
			error.put("description", errorMessage);
		}
		
		response.put("status", false);
		response.put("message", "Push notification failed");
		response.put("error", error);
		response.put("data", null);
		
		return ResponseEntity.badRequest().body(response);
	}
}
}