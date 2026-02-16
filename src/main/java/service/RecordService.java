package com.example.jsongroupby.service;

import com.example.jsongroupby.entity.RecordEntity;
import com.example.jsongroupby.repository.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RecordService {

    private final RecordRepository recordRepository;

    public RecordService(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    public RecordEntity saveRecord(RecordEntity record) {
        return recordRepository.save(record);
    }

    // Get all records
    public List<RecordEntity> getAll() {
        return recordRepository.findAll();
    }

    // GROUP BY logic
    public Map<String, List<RecordEntity>> groupBy(String field) {
        List<RecordEntity> records = recordRepository.findAll();

        return switch (field) {
            case "category" -> records.stream()
                    .collect(Collectors.groupingBy(RecordEntity::getCategory));

            case "type" -> records.stream()
                    .collect(Collectors.groupingBy(RecordEntity::getType));

            default -> throw new IllegalArgumentException(
                    "Invalid group by field. Allowed values: category, type"
            );
        };
    }

    // SORT BY logic
    public List<RecordEntity> sortBy(String field, String order) {
        List<RecordEntity> records = recordRepository.findAll();

        Comparator<RecordEntity> comparator = switch (field) {
            case "amount" -> Comparator.comparing(RecordEntity::getAmount);
            case "category" -> Comparator.comparing(RecordEntity::getCategory);
            case "type" -> Comparator.comparing(RecordEntity::getType);

            default -> throw new IllegalArgumentException(
                    "Invalid sort field. Allowed values: amount, category, type"
            );
        };

        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }

        return records.stream()
                .sorted(comparator)
                .toList();
    }
}
