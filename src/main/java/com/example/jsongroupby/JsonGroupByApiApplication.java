package com.example.jsongroupby;

import com.example.jsongroupby.entity.RecordEntity;
import com.example.jsongroupby.service.RecordService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class JsonGroupByApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(JsonGroupByApiApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(RecordService recordService) {
        return args -> {
            recordService.saveRecord(new RecordEntity("Food", "Expense", 200));
            recordService.saveRecord(new RecordEntity("Food", "Expense", 300));
            recordService.saveRecord(new RecordEntity("Travel", "Expense", 1500));
            recordService.saveRecord(new RecordEntity("Travel", "Expense", 2500));
            recordService.saveRecord(new RecordEntity("Salary", "Income", 50000));
        };
    }
}
