package com.iplacex.discografia.repository;

import com.iplacex.discografia.domain.Disco;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DiscoRepository extends MongoRepository<Disco, String> {
}
