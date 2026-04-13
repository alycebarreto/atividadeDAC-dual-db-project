package com.example.dualdb.repository.mongo;

import com.example.dualdb.model.mongo.TbData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TbDataMongoRepository extends MongoRepository<TbData, String> {
}
