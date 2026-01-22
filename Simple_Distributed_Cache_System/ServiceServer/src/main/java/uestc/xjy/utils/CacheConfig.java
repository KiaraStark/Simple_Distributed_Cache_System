package uestc.xjy.utils;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class CacheConfig {

    @Value("${node.addresses}")
    private String nodeAddresses;

    @Value("${node.id}")
    private int nodeId;

    @Bean
    public List<String> cacheNodes() {
        return Arrays.asList(nodeAddresses.split(","));
    }

    @Bean
    public int currentNodeId() {
        return nodeId;
    }
}