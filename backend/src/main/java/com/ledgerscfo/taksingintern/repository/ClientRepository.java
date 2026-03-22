package com.ledgerscfo.taksingintern.repository;

import com.ledgerscfo.taksingintern.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
