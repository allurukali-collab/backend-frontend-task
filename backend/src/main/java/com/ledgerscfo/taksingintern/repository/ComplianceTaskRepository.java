package com.ledgerscfo.taksingintern.repository;

import com.ledgerscfo.taksingintern.entity.ComplianceTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplianceTaskRepository extends JpaRepository<ComplianceTask, Long> {
    List<ComplianceTask> findByClientIdOrderByDueDateAsc(Long clientId);
}
