package com.stephen.example.kafkaSpringBoot.service;

import com.stephen.example.kafkaSpringBoot.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

@Service
@Slf4j
public class EmployeeMessageService {

    @Autowired
    KafkaTemplate<String,Employee> kafkaTemplate;

    @Value("${spring.kafka.topic}")
    String kafkaProducerTopic;

    public String produceMessage(Employee employee){
        //employee.setId(ThreadLocalRandom.current().nextInt(1000, 10001));


        CompletableFuture<SendResult<String, Employee>> future = kafkaTemplate.send(kafkaProducerTopic,employee.getDept(),employee);
        future.whenComplete((result, ex)->{
            if (null == ex){
                log.info("Successfully published to topic:{} partition:{} offset:{} and message:{}",kafkaProducerTopic,
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset(),
                        employee);
            }else {
                log.error("Error while publishing to topic:{} with message:{}",kafkaProducerTopic,employee);
            }
        });


        return employee.getId()+"Published";

    }
}
