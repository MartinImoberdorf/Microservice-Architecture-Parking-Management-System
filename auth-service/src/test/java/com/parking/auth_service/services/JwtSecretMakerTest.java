package com.parking.auth_service.services;

import io.jsonwebtoken.Jwts;
import jakarta.xml.bind.DatatypeConverter;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;

public class JwtSecretMakerTest {
    @Test
    public void generateSecretKey(){
        SecretKey key = Jwts.SIG.HS512.key().build();
        String encoderKey = DatatypeConverter.printHexBinary(key.getEncoded());
        System.out.println(encoderKey);
    }
}
