package com.evs.user.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

import com.evs.user.enums.Role;

@Entity
@Table( name = "users",
		uniqueConstraints = {	
    @UniqueConstraint(columnNames = "email")
    
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
//
    @NotBlank(message = "Password is required")
    private String password;
//
//    @NotBlank(message = "Aadhaar number is required")
//    @Size(min = 12, max = 12, message = "Aadhaar number must be 12 digits")
//    private String aadhaarNumber;

    @NotNull(message = "Mention Role")
    @Enumerated(EnumType.STRING)
    private Role role;

//    @Past(message = "Date of birth must be in the past")
//    private LocalDate dateOfBirth;
//
//
//    @NotNull(message = "Specify Gender")
//    @Enumerated(EnumType.STRING)
//    private Gender gender;

//    @NotBlank(message = "State is required")
//    private String state;
//
//    @NotBlank(message = "District is required")
//    private String district;

    private LocalDate registeredDate;
    
    @PrePersist
    public void prePersist() {
        this.registeredDate = LocalDate.now();
    }
}
