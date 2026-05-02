package com.example.springbootwebsocket.config;

import com.example.springbootwebsocket.dto.Greeting;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;
import java.util.Random;

@EnableScheduling
@Configuration
public class SchedulerConfig {

    private final List<String> list = List.of("Biomarkers", "Histology", "Staging", "Medication");

    private static final Random random;

    @Autowired
    SimpMessagingTemplate template;

    static {
        random = new Random();
    }

    @Scheduled(fixedDelay = 3000)
    public void sendAdhocMessages() {
        template.convertAndSend("/topic/greetings", new Greeting("Fhir Resource : '" + list.get(random.nextInt(list.size())) + "' Updated"));
    }
}
