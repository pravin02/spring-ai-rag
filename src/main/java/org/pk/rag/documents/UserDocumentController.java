package org.pk.rag.documents;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/rag/documents")
public class UserDocumentController {

    private final UserDocumentRepository repository;

    public UserDocumentController(final UserDocumentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Flux<UserDocument> getUsers() {
        return repository.findAll();
    }

    @PostMapping
    public Mono<UserDocument> addUser(@RequestBody UserDocument document) {
        return repository.save(document);
    }

}
