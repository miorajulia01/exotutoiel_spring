package com.example.demo.controller;

import com.example.demo.modele.SayHelloModele;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greeting {
    @GetMapping("/greeting")
    public ResponseEntity<SayHelloModele> greetingUser(
            @RequestParam (defaultValue = "World") String name
    ) {
        return ResponseEntity.ok(new SayHelloModele(1, "Hello, " + name + "!"));
    }

}
