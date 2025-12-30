package com.paypal.reward_service.config;


import com.paypal.commonlib.dto.TransactionEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;


@Configuration
public class KafkaConsumer {
    @Bean
    ConcurrentKafkaListenerContainerFactory<String, TransactionEvent> concurrentKafkaListenerContainerFactory(ConsumerFactory<String,TransactionEvent> consumerFactory){
        ConcurrentKafkaListenerContainerFactory factory = new ConcurrentKafkaListenerContainerFactory();
        factory.setConsumerFactory(consumerFactory);

        FixedBackOff fixedBackOff = new FixedBackOff(2000L,2);
        DefaultErrorHandler errorHandler = new DefaultErrorHandler();
        errorHandler.setCommitRecovered(false);
        factory.setCommonErrorHandler(errorHandler);
        return factory;
    }
}
