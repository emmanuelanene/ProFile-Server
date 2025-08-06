package com.profile.backend.features.authentication.utils;

import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Component
public class Encoder {
    public String encode(CharSequence rawPassword) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

            byte[] hashedPassword = messageDigest.digest(rawPassword.toString().getBytes());

            return Base64.getEncoder().encodeToString(hashedPassword);
        }

        catch (NoSuchAlgorithmException e) {
            throw new NoSuchAlgorithmException("Error Encoding Password", e);
        }
    }


    public Boolean matches(CharSequence rawPassword, String encodedPassword) throws NoSuchAlgorithmException {
        return encode(rawPassword).equals(encodedPassword);
    }
}
