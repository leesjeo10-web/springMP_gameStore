package org.example.mp_webgamestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String  home(){
        return "게임 아이템 상점입니다.";
    }
    @GetMapping("/about")
    public String store(){
        return "Spring Boot로 만든 상점입니다.";
    }
}
