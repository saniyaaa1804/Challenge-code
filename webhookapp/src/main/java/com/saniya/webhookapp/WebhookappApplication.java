package com.example.demo;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@SpringBootApplication
public class WebhookappApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebhookappApplication.class, args);
	}

	@Bean
	CommandLineRunner run() {
		return args -> {

			RestTemplate restTemplate = new RestTemplate();

			// STEP 1 API
			String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

			Map<String, String> request = new HashMap<>();
			request.put("name", "Your Name");
			request.put("regNo", "12345"); // your reg no
			request.put("email", "your@email.com");

			ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

			System.out.println(response.getBody());

			// STEP 2 (Replace these after getting response)
			String webhook = "PASTE_WEBHOOK_URL";
			String token = "PASTE_TOKEN";

			String finalQuery = "SELECT * FROM table_name"; // your SQL

			HttpHeaders headers = new HttpHeaders();
			headers.set("Authorization", token);
			headers.setContentType(MediaType.APPLICATION_JSON);

			Map<String, String> body = new HashMap<>();
			body.put("finalQuery", finalQuery);

			HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

			ResponseEntity<String> result = restTemplate.postForEntity(webhook, entity, String.class);

			System.out.println(result.getBody());
		};
	}
}