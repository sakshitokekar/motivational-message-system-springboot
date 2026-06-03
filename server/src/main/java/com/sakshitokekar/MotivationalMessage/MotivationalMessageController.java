package com.sakshitokekar.MotivationalMessage;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class MotivationalMessageController {

    @Autowired
    MotivationalMessageService service;

    @GetMapping("/ab")
    public String ab() {
        return service.ab();
    }

    @GetMapping("/gm")
    public String gm() {
        return service.gm();
    }

}
