package com.ijse.hdse.AAD.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long schoolId;
    private String location;
    private String schoolName;

    @OneToMany(mappedBy = "school",cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    List<Student> studentList;
}
