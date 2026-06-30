package com.github.hienlamdev.subject1.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Task {
    private Long id;
    private String title;
    private String description;
    private String priority;
    private User assignedTo;
}
