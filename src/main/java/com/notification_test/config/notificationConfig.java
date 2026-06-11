package com.notification_test.config;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import java.io.FileInputStream;
public class notificationConfig {

public static void initialize() {
	try {
		FileInputStream serviceAccount =
				new FileInputStream("src/main/resources/firebase.json");
		FirebaseOptions options = new FirebaseOptions.Builder()
										  .setCredentials(GoogleCredentials.fromStream(serviceAccount))
										  .build();
		
		
		if (FirebaseApp.getApps().isEmpty()) {
			System.out.println("Apps: " + FirebaseApp.getApps().size());
			FirebaseApp.initializeApp(options);
		}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}
}
