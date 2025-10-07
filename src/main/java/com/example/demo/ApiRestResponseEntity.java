package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import com.example.demo.dto.Status;

@RestController
@RequestMapping("/api/v1")
public class ApiRestResponseEntity {

    @GetMapping("/hello")
    public Mono<ResponseEntity<Status>> hello() {
        return Mono.just(ResponseEntity.ok(Status.builder().message("Hello, World!").build()));
    }
    
}
