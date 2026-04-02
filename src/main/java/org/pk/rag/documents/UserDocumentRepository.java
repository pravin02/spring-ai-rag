package org.pk.rag.documents;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDocumentRepository extends ReactiveMongoRepository<UserDocument, Long> {
}
