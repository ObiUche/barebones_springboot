package com.example.battleground.controller;


import com.example.battleground.entity.Knight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.example.battleground.service.MyService;

@Controller
public class RoarController {

    private final Knight knight;


    @Autowired
    public RoarController(Knight knight){
        this.knight = knight;
    }

    @GetMapping("/api/knight")
    @ResponseBody
    public String battleComplete(){
        return knight.slayDragon();
    }



    @GetMapping("/api/password")
    @ResponseBody
    public String viewPassword(){
        return MyService.getPassword();
    }


}
