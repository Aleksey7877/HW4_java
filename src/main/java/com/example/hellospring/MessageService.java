package com.example.hellospring;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {
    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
        initializeSampleData();
    }

    private void initializeSampleData() {
        repository.save(new Message("Hello, Spring!", "system"));
        repository.save(new Message("In-memory storage works", "system"));
    }

    public List<Message> getLastMessages(int limit) {
        return repository.findLast(limit);
    }

    public Message addMessage(String content, String author) {
        String a = (author == null || author.isBlank()) ? "anonymous" : author.trim();
        return repository.save(new Message(content, a));
    }
}
