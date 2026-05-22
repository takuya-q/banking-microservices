package controller.kafka;

import models.RateDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;
import org.springframework.kafka.support.converter.RecordMessageConverter;
import org.springframework.kafka.support.converter.StringJsonMessageConverter;

import java.time.Duration;

@Configuration
public class KafkaConfig {
    @Value("${kafka.reply.timeout-seconds:20}")
    private long replyTimeout;

    @Bean
    public ConcurrentMessageListenerContainer<String, RateDto> repliesContainer
            (ConcurrentKafkaListenerContainerFactory<String, RateDto> concurrentFactory) {
        ConcurrentMessageListenerContainer<String, RateDto> container = concurrentFactory.createContainer("rates.reply.topic");
        container.getContainerProperties().setGroupId("bank-replies-group");
        return container;
    }

    @Bean
    public ReplyingKafkaTemplate<String, String, RateDto> replyingTemplate(ProducerFactory<String, String> producerFactory
            , ConcurrentMessageListenerContainer<String, RateDto> container) {
        ReplyingKafkaTemplate<String, String, RateDto> template = new ReplyingKafkaTemplate<>(producerFactory, container);
        container.getContainerProperties().setMessageListener(template);
        template.setDefaultReplyTimeout(Duration.ofSeconds(replyTimeout));
        return template;
    }
}
