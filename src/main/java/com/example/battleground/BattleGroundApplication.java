package com.example.battleground;

import com.example.battleground.service.MyService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BattleGroundApplication {

    public static void main(String[] args) {
        SpringApplication.run(BattleGroundApplication.class, args);
        System.out.println(MyService.getPassword());
    }

}
