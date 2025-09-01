package com.example.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@Profile("dev")
public class KafkaConfigProduction {

    @Bean
    public NewTopic topic(){
        return TopicBuilder.name("Topic-1-prod")
                .partitions(1)
                .build();
    }
}
