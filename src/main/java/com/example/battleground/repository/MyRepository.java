package com.example.battleground.repository;

import com.example.battleground.entity.Knight;
import org.springframework.stereotype.Repository;

@Repository
public class MyRepository {
    private final Knight knight;

    public MyRepository(Knight knight) {
        this.knight = knight;
    }

    public void save(){}


    public Knight findbyId(){
        return knight;
    }

}
