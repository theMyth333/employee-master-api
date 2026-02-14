package com.example.employee_master.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String department;
}

// ✅ @Entity → marks it as JPA entity
// ✅ @Id → primary key
// ✅ @GeneratedValue → auto increment
// ✅ Lombok removes boilerplate getters/setters