package com.smart.packagesystem.config;

// import java.util.HashMap;
// import java.util.Map;
// import org.apache.kafka.clients.consumer.ConsumerConfig;
// import org.apache.kafka.common.serialization.StringDeserializer;
// import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

// import com.smart.packagesystem.model.PackageEvent;
@Configuration
@EnableKafka
public class KafkaConsumerConfig {

    // @Bean
    // public ConsumerFactory<String, PackageEvent> consumerFactory() {
    //     Map<String, Object> props = new HashMap<>();
    //     props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
    //     props.put(ConsumerConfig.GROUP_ID_CONFIG, "package-tracking-group");
    //     props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
    //     props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
    //     JsonDeserializer<PackageEvent> deserializer = new JsonDeserializer<>(PackageEvent.class, false);
    //     deserializer.addTrustedPackages("*");
    //     return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(), deserializer);
    // }
    // @Bean
    // public ConcurrentKafkaListenerContainerFactory<String, PackageEvent> kafkaListenerContainerFactory() {
    //     ConcurrentKafkaListenerContainerFactory<String, PackageEvent> factory
    //             = new ConcurrentKafkaListenerContainerFactory<>();
    //     factory.setConsumerFactory(consumerFactory());
    //     return factory;
    // }
}
