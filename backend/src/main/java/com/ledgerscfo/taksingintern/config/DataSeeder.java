package com.ledgerscfo.taksingintern.config;

import com.ledgerscfo.taksingintern.entity.Client;
import com.ledgerscfo.taksingintern.entity.ComplianceTask;
import com.ledgerscfo.taksingintern.entity.TaskPriority;
import com.ledgerscfo.taksingintern.entity.TaskStatus;
import com.ledgerscfo.taksingintern.repository.ClientRepository;
import com.ledgerscfo.taksingintern.repository.ComplianceTaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(ClientRepository clientRepository, ComplianceTaskRepository taskRepository) {
        return args -> {
            if (clientRepository.count() > 0) {
                return;
            }

            Client alpha = clientRepository.save(new Client("Alpha Finserve Pvt Ltd", "India", "Private Limited"));
            Client beta = clientRepository.save(new Client("Beta Logistics LLC", "UAE", "LLC"));
            Client gamma = clientRepository.save(new Client("Gamma Retail Inc", "Singapore", "Corporation"));

            List<ComplianceTask> tasks = List.of(
                    new ComplianceTask(alpha, "GST Return Filing", "File monthly GST return", "Tax", LocalDate.now().plusDays(2), TaskStatus.PENDING, TaskPriority.HIGH),
                    new ComplianceTask(alpha, "TDS Payment", "Deposit TDS for contractors", "Payroll", LocalDate.now().minusDays(3), TaskStatus.PENDING, TaskPriority.HIGH),
                    new ComplianceTask(alpha, "Board Resolution Update", "Upload signed board resolution", "Legal", LocalDate.now().plusDays(7), TaskStatus.IN_PROGRESS, TaskPriority.MEDIUM),
                    new ComplianceTask(beta, "VAT Filing", "Quarterly VAT filing", "Tax", LocalDate.now().plusDays(5), TaskStatus.PENDING, TaskPriority.HIGH),
                    new ComplianceTask(beta, "Trade License Renewal", "Renew business trade license", "License", LocalDate.now().minusDays(5), TaskStatus.PENDING, TaskPriority.HIGH),
                    new ComplianceTask(gamma, "Annual Return", "Submit annual return", "Secretarial", LocalDate.now().plusDays(10), TaskStatus.PENDING, TaskPriority.MEDIUM),
                    new ComplianceTask(gamma, "Corporate Tax Registration", "Register for corporate tax portal", "Tax", LocalDate.now().minusDays(1), TaskStatus.COMPLETED, TaskPriority.LOW)
            );

            taskRepository.saveAll(tasks);
        };
    }
}
