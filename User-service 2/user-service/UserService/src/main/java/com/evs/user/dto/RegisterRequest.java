package com.evs.user.dto;


import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

import com.evs.user.enums.Gender;
import com.evs.user.enums.Role;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    @Size(min = 12, max = 12)
    private String aadhaarNumber;

    private Role role;

    @Past
    private LocalDate dateOfBirth;

    private Gender gender;

    @NotBlank
    private String state;

    @NotBlank
    private String district;
}
