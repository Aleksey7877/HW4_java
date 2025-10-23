package com.example.hellospring;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {
    private final MessageService service;

    public HelloController(MessageService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String root() {
        return "Hello, World!";
    }

    // Ограничение: по умолчанию 30 последних, но можно override через ?limit=10
    @GetMapping("/messages")
    public List<Message> getMessages(@RequestParam(name = "limit", defaultValue = "30") int limit) {
        if (limit <= 0) limit = 30;
        return service.getLastMessages(limit);
    }

    // Добавление сообщения: JSON с полями content и author
    @PostMapping("/messages")
    public Message create(@RequestBody Message body) {
        if (body == null || body.getContent() == null || body.getContent().isBlank()) {
            throw new IllegalArgumentException("content is required");
        }
        return service.addMessage(body.getContent(), body.getAuthor());
    }
}
