package com.example.bookmyshowlld.services;

import org.springframework.stereotype.Component;

@Component
public interface CacheService {
    void set(String key, Object value);
    Object get(String key);
    void deleteAllKeys();
    void getAllKeysAndValues();
}
