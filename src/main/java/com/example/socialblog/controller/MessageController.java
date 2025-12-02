package com.example.socialblog.controller;

import com.example.socialblog.entity.Message;
import com.example.socialblog.entity.User;
import com.example.socialblog.service.MessageService;
import com.example.socialblog.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final MessageService messageService;
    private final UserService userService;

    public MessageController(MessageService messageService, UserService userService) {
        this.messageService = messageService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<Message>> list() {
        return ResponseEntity.ok(messageService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Message> get(@PathVariable Long id) {
        return messageService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Message> create(@Valid @RequestBody Message msg, @RequestParam(required = false) String username) {
        // minimal: attach author if username provided
        if (username != null) {
            userService.findByUsername(username).ifPresent(msg::setAuthor);
        }
        Message created = messageService.create(msg);
        return ResponseEntity.created(URI.create("/api/messages/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Message> update(@PathVariable Long id, @Valid @RequestBody Message msg) {
        try {
            Message updated = messageService.update(id, msg);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        messageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
