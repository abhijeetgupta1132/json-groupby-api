package com.example.jsongroupby.entity;

import jakarta.persistence.*;

@Entity
public class RecordEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;
    private String type;
    private Integer amount;

    // REQUIRED by JPA
    public RecordEntity() {}


    public RecordEntity(String category, String type, Integer amount) {
        this.category = category;
        this.type = type;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public String getType() {
        return type;
    }

    public Integer getAmount() {
        return amount;
    }


    public void setCategory(String category) {
        this.category = category;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
