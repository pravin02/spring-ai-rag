package org.pk.rag.documents;

import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDocumentRepository extends MongoRepository<UserDocument, Long> {

    @Aggregation(pipeline = {
            "{'$vectorSearch': { 'index': 'vector_index', 'path': 'embedding', 'queryVector': ?0, 'numCandidates': 10, 'limit': 10 } }",
            "{ $project: { embedding: 0 } }",
    })
    List<UserDocument> similaritySearch(float[] queryEmbedding);
}
