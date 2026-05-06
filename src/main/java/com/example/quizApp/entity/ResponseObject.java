package com.example.quizApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
@RequiredArgsConstructor
public class ResponseObject {
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getResponses() {
        return response;
    }

    public void setResponses(String response) {
        this.response = response;
    }

    @Id
    private Integer id;
    private String response;
}
