package uestc.xjy.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.Map;
import org.springframework.data.redis.core.StringRedisTemplate;

@RestController
public class CacheController {
    private final StringRedisTemplate redisTemplate;
    private static final Logger logger = LoggerFactory.getLogger(CacheController.class);

    public CacheController(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping(path = "/", consumes = "application/json;charset=utf-8")
    public ResponseEntity<Void> setCache(@RequestBody Map<String, String> data) {
        for (Map.Entry<String, String> entry : data.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            redisTemplate.opsForValue().set(key, value);
            logger.info("Set key: {} = {}", key, value);
        }
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{key}")
    public ResponseEntity<Map<String, String>> getCache(@PathVariable String key) {
        logger.info("GET key: {}", key);
        String value = redisTemplate.opsForValue().get(key);
        if (value != null) {
            Map<String, String> response = new HashMap<>();
            response.put(key, value);
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<Integer> deleteCache(@PathVariable String key) {
        boolean keyExists = redisTemplate.hasKey(key);
        int deletedCount = 0;
        if (keyExists) {
            redisTemplate.delete(key);
            deletedCount = 1;
            logger.info("Deleted key: {}", key);
        }

        return ResponseEntity.ok(deletedCount);
    }
}