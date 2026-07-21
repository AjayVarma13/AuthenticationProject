package com.example.auth.util;

import java.security.SecureRandom;
import java.util.Base64;

public class SecretGenerator {

    public static void main(String[] args) {

        byte[] key = new byte[64];

        SecureRandom secureRandom =
                new SecureRandom();

        secureRandom.nextBytes(key);

        String secret =
                Base64.getEncoder()
                        .encodeToString(key);

        System.out.println(secret);
    }
}