package com.stephen.example.kafkaSpringBoot.listener;


import com.stephen.example.kafkaSpringBoot.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.PartitionOffset;
import org.springframework.kafka.listener.ConsumerSeekAware;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
@Slf4j
public class KafkaConsumerListener implements ConsumerSeekAware {

    private ConsumerSeekCallback callback;

    @Override
    public void registerSeekCallback(ConsumerSeekCallback callback) {
        this.callback = callback;
    }
    @Override
    public void onPartitionsAssigned(
            Map<TopicPartition, Long> assignments,
            ConsumerSeekCallback callback) {

        // Seek to beginning ONLY ONCE when partitions are assigned
        //assignments.forEach((tp, offset) -> callback.seekToBeginning(Collections.singleton(tp)));
    }


    //@KafkaListener(id = "consumerId",topics = "${spring.kafka.topic}")
    @KafkaListener(id = "consumerId", topicPartitions ={ @org.springframework.kafka.annotation.TopicPartition(topic = "${spring.kafka.topic}",
                    partitionOffsets = @PartitionOffset(partition = "0-3", initialOffset = "0"))
            })
    public void consumeMessages(List<ConsumerRecord<String,Employee>> consumerRecords){

        Map<Integer, ExecutorService> partitionedExecutors = new ConcurrentHashMap<>();
        for(ConsumerRecord<String,Employee> record:consumerRecords) {
            partitionedExecutors.computeIfAbsent(record.partition(), p -> Executors.newSingleThreadExecutor())
                    .submit(()->{
                        log.info("Received Key: {} message:{} with partition:{} offset:{}", record.key(), record.value(), record.partition(), record.offset());
                    });

        }


    }
}
