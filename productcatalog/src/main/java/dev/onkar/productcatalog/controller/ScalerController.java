package dev.onkar.productcatalog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ScalerController {

    @GetMapping("/hi")
    public String hiEveryone(){
      return ("Hey Scalersssss Students HIIII");
    }
}
