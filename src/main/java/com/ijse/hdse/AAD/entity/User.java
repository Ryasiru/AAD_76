package com.ijse.hdse.AAD.entity;

import com.ijse.hdse.AAD.enumaration.UserStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Data // gives setters, getters, toString(), equals()
@NoArgsConstructor // default constructor
@AllArgsConstructor // all arguments constructor
@Entity // defines this class as a entity / table
public class User {
    @Id // define this variable as a primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment mechanism
    private long userId;
    private String firstName;
    private String lastName;
    private Date dob;
    @Enumerated(EnumType.STRING) // search and save this enum as String
    private UserStatus status;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    List<UserDepartment> userDepartmentList;
}
