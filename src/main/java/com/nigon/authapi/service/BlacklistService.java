package com.nigon.authapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class BlacklistService {

    private final StringRedisTemplate stringRedisTemplate;

    public void revokeToken(String jti, Duration expiration) {

        String key = "revoked:" + jti;

        stringRedisTemplate.opsForValue().set(key, "true", expiration);

    }

    public boolean isRevoked(String jti) {

        String key = "revoked:" + jti;

        String encontrou = stringRedisTemplate.opsForValue().get(key);

        // se encontrou for diferente de nulo, entrega true, se não false
        return encontrou != null;
    }

}
