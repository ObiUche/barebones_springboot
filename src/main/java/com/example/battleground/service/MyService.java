package com.example.battleground.service;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCrypt;

@Service
public class MyService {

    //Facade design pattern
    private static String generatePasswordHash(){
        return BCrypt.hashpw("Hello World", BCrypt.gensalt(10));
    }

    public static String getPassword(){
        return generatePasswordHash();

    }

}
