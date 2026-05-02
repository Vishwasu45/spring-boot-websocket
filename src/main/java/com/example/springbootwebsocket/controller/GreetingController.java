package com.example.springbootwebsocket.controller;

import com.example.springbootwebsocket.dto.Greeting;
import com.example.springbootwebsocket.dto.HelloMessage;
import com.example.springbootwebsocket.dto.User;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.util.HtmlUtils;

import java.util.ArrayList;
import java.util.List;

@Controller
public class GreetingController {

    List<User> users = new ArrayList<>();

    @MessageMapping("/hello")
    @SendTo("/topic/greetings")
    public Greeting greeting(HelloMessage message) throws Exception {
        Thread.sleep(1000); // simulated delay
        return new Greeting(HtmlUtils.htmlEscape(message.getName()));
    }
}
