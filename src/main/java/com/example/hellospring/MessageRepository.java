package com.example.hellospring;

import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class MessageRepository {
    private final Map<Long, Message> storage = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    public Message save(Message message) {
        if (message.getId() == null) {
            message.setId(idCounter.incrementAndGet());
        }
        storage.put(message.getId(), message);
        return message;
    }

    public Message findById(Long id) {
        return storage.get(id);
    }

    public Iterable<Message> findAll() {
        return storage.values();
    }

    public List<Message> findLast(int limit) {
        return storage.values().stream()
                .sorted(Comparator.comparing(Message::getId).reversed()) // по убыванию id
                .limit(limit)
                .collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }

    public void clear() {
        storage.clear();
        idCounter.set(0);
    }
}
