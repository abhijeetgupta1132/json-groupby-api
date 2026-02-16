package com.example.jsongroupby.controller;

import com.example.jsongroupby.entity.RecordEntity;
import com.example.jsongroupby.service.RecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    @GetMapping
    public List<RecordEntity> getAllRecords() {
        return recordService.getAll();
    }

    // GROUP BY
    @GetMapping("/group-by")
    public Map<String, List<RecordEntity>> groupBy(
            @RequestParam String field
    ) {
        return recordService.groupBy(field);
    }

    // SORT BY
    @GetMapping("/sort")
    public List<RecordEntity> sortRecords(
            @RequestParam String field,
            @RequestParam(defaultValue = "asc") String order
    ) {
        return recordService.sortBy(field, order);
    }

}
