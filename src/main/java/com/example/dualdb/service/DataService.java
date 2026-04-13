package com.example.dualdb.service;

import com.example.dualdb.dto.DataRequest;
import com.example.dualdb.dto.DataResponse;
import com.example.dualdb.model.mongo.TbData;
import com.example.dualdb.model.postgres.DataEntity;
import com.example.dualdb.repository.mongo.TbDataMongoRepository;
import com.example.dualdb.repository.postgres.DataJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DataService {

    private final DataJpaRepository dataJpaRepository;
    private final TbDataMongoRepository tbDataMongoRepository;

    public DataResponse save(DataRequest request) {
        // Save to PostgreSQL
        DataEntity entity = DataEntity.builder()
                .code(request.getCode())
                .text(request.getText())
                .confirmed(request.getConfirmed())
                .build();

        DataEntity savedEntity = dataJpaRepository.save(entity);
        log.info("Saved to PostgreSQL with id: {}", savedEntity.getId());

        // Save to MongoDB
        TbData document = TbData.builder()
                .code(request.getCode())
                .text(request.getText())
                .confirmed(request.getConfirmed())
                .build();

        TbData savedDocument = tbDataMongoRepository.save(document);
        log.info("Saved to MongoDB with id: {}", savedDocument.getId());

        return DataResponse.builder()
                .postgresId(savedEntity.getId())
                .mongoId(savedDocument.getId())
                .code(savedEntity.getCode())
                .text(savedEntity.getText())
                .confirmed(savedEntity.getConfirmed())
                .build();
    }
}
