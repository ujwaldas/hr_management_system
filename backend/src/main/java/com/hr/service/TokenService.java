package com.hr.service;

import com.hr.entity.User;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenService {
    
    private final Map<String, User> tokenStore = new ConcurrentHashMap<>();
    
    public void storeToken(String token, User user) {
        tokenStore.put(token, user);
    }
    
    public User getUserFromToken(String token) {
        return tokenStore.get(token);
    }
    
    public void removeToken(String token) {
        tokenStore.remove(token);
    }
    
    public boolean isValidToken(String token) {
        return tokenStore.containsKey(token);
    }
} 