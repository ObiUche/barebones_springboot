package com.example.battleground.entity;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Knight {

    private final Dragon dragon;

    @Autowired  // Inject the instance of the dragon into the knight class
    public Knight(Dragon dragon){
        this.dragon = dragon;
    }

    public String slayDragon(){
        return dragon.slayDragon() + " dragon destroyed";

    }

}
