package com.example.taskmanager.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class TaskRequest {

    private String title;
    private String description;
    private String status;
}