package com.example.battleground.entity;


import org.springframework.stereotype.Component;

@Component // Create an instance of the dragon and oversee its lifecycle
public class Dragon {

    public String slayDragon(){
        return "ROOOOAARHRRH";
    }
}
