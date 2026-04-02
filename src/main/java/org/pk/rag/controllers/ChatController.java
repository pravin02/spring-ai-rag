package org.pk.rag.controllers;

import org.pk.rag.documents.UserDocument;
import org.pk.rag.documents.UserDocumentRepository;
import org.springframework.ai.embedding.EmbeddingModel;


import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/rag/chat")
public class ChatController {

    @Autowired
    private EmbeddingModel embeddingModel;

    @Autowired
    private UserDocumentRepository userDocumentRepository;


    @GetMapping
    public float[] chat(@RequestParam String message) {
        return embeddingModel.embed(message);
    }
}


