package com.example.dualdb.repository.postgres;

import com.example.dualdb.model.postgres.DataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataJpaRepository extends JpaRepository<DataEntity, Long> {
}
