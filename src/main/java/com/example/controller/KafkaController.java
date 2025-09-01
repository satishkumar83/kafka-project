package com.example.controller;

import com.example.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/send")
    public String sendMessage(@RequestParam("message") String message) throws InterruptedException {
        int range = 10;
        while (range > 0) {
            kafkaService.sendMessage(message + Math.random());
            Thread.sleep(1000);
            range --;
        }
        return "Message sent: " + message;
    }

}
