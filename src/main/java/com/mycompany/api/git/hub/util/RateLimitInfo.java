package com.mycompany.api.git.hub.util;

import java.net.http.HttpHeaders;

public class RateLimitInfo {

    public static void printRateLimit(HttpHeaders headers) {
        headers.firstValue("X-RateLimit-Limit").ifPresent(limit ->
            System.out.println("🔹 Límite total: " + limit)
        );
        headers.firstValue("X-RateLimit-Remaining").ifPresent(remain ->
            System.out.println("🔹 Peticiones restantes: " + remain)
        );
        headers.firstValue("X-RateLimit-Reset").ifPresent(reset ->
            System.out.println("🔹 Reinicio del límite (timestamp): " + reset)
        );
    }
}
