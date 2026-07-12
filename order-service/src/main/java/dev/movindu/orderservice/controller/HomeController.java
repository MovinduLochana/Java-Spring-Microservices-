package dev.movindu.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/data")
    public String data() {
        return "Hello from Order Service";
    }

}
