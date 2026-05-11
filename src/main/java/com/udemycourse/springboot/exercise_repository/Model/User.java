package com.udemycourse.springboot.exercise_repository.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, message = "Name must be more than 4 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;


    @NotEmpty(message = "Username cannot be empty")
    @Size(min = 5 , message = "Username must be more than 4 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username can contain letters, numbers and underscore only")
    @Column(columnDefinition = "varchar(20) unique not null")
    private String username;


    @NotEmpty(message = "Password cannot be empty")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).{6,}$", message = "Password must contain letters and numbers")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;


    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email must be valid")
    @Column(columnDefinition = "varchar(30) unique not null ")
    private String email;


    @NotEmpty(message = "Role cannot be empty")
    @Pattern(regexp = "(?i)^(user|admin)$", message = "Role must be user or admin only")
    @Column(columnDefinition = "varchar(10) not null")
    private String role;

    @NotNull(message = "Age cannot be null")
    @Positive(message = "Age must be positive")
    @Column(columnDefinition = "int not null")
    private Integer age;




}
