package dev.movindu.userservice.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home(OAuth2AuthenticationToken token) {

        var user = token.getPrincipal().getAttributes();

        IO.println(user.toString());

        return user.entrySet().stream()
                .map(entry -> entry.getKey() + ": " + entry.getValue() + "\n")
                .collect(Collectors.joining());
    }

}
