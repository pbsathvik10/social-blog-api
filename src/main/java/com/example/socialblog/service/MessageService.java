package com.example.socialblog.service;

import com.example.socialblog.entity.Message;
import com.example.socialblog.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository repo;

    public MessageService(MessageRepository repo) { this.repo = repo; }

    public List<Message> listAll() { return repo.findAll(); }

    public Message create(Message msg) { return repo.save(msg); }

    public Optional<Message> getById(Long id) { return repo.findById(id); }

    public Message update(Long id, Message updated) {
        return repo.findById(id).map(m -> {
            m.setContent(updated.getContent());
            return repo.save(m);
        }).orElseThrow(() -> new RuntimeException("Message not found"));
    }

    public void delete(Long id) { repo.deleteById(id); }
}
