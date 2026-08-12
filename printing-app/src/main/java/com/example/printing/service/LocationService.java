package com.example.printing.service;

import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class LocationService {
    public static String getCityFromCoordinates(double lat, double lon) {
        try {
            String url = String.format(
                "https://nominatim.openstreetmap.org/reverse?format=json&lat=%f&lon=%f",
                lat, lon
            );

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "MyApp/1.0 (your@email.com)");
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<String> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, String.class
            );

            String responseBody = response.getBody();
            System.out.println("Response: " + responseBody);

            JSONObject json = new JSONObject(responseBody);

            // Safely navigate JSON
            if (json.has("address")) {
                JSONObject address = json.getJSONObject("address");
                return address.optString("city", "Unknown");
            }

            return "Unknown";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error";
        }
    }
}
