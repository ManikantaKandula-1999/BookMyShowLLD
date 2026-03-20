package com.example.bookmyshowlld.services;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisCacheService implements CacheService{

    private final StringRedisTemplate stringRedisTemplate;


    public RedisCacheService(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public void set(String key, Object value){
        stringRedisTemplate.opsForValue().set(key, value.toString(), 2, TimeUnit.MINUTES);
    }

    @Override
    public Object get(String key){
        return stringRedisTemplate.opsForValue().get(key);
    }

    @Override
    public void deleteAllKeys(){
        stringRedisTemplate.delete(stringRedisTemplate.keys("*"));
    }

    @Override
    public void getAllKeysAndValues(){
        stringRedisTemplate.keys("*").forEach(key -> System.out.println("Key: " + key + ", Value: " + stringRedisTemplate.opsForValue().get(key)));
    };
}
