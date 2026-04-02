package org.pk.rag.documents;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rag/documents")
public class UserDocumentController {

    private final UserDocumentRepository repository;

    public UserDocumentController(final UserDocumentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<UserDocument> getDocuments() {
        return repository.findAll();
    }

    @PostMapping
    public UserDocument addDocument(@RequestBody UserDocument document) {
        return repository.save(document);
    }

}
