package com.sakshitokekar.MotivationalMessage;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class MotivationalMessageService {

    @Autowired
    StatsService stats;

    public String gm() {

        stats.increment();

        String msgs[] = {
            "Believe in yourself!",
            "You can do it!",
            "Never give up!",
            "Success is coming!",
            "Stay positive, work hard!",
            "Dream big, act bigger!",
            "Consistency is key!",
            "Push your limits!"
        };

        int r = (int)(Math.random() * msgs.length);
        return msgs[r];
    }

    public String ab() {
        return "App by Sakshi Tokekar";
    }
}
