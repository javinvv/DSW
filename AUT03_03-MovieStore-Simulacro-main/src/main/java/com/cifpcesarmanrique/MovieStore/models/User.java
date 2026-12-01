package com.cifpcesarmanrique.MovieStore.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "Este campo no puede estar vacío")
    @NotEmpty(message = "Este campo no puede estar en blanco")
    @Column(unique = true)
    private String movieFan;

    @NotNull(message = "Este campo no puede estar vacío")
    @NotEmpty(message = "Este campo no puede estar en blanco")
    @Email(message = "Este campo ha de ser un email válido")
    @Column(unique = true)
    private String email;

    @NotNull(message = "Este campo no puede estar vacío")
    @NotEmpty(message = "Este campo no puede estar en blanco")
    @Size(min=5, message = "La clave ha de tener al menos 5 caracteres")
    private String password;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinTable(
            name= "user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles = new ArrayList<>();

    public User(String movieFan, String password, String email, List<Role> roles) {
        this.movieFan = movieFan;
        this.password = password;
        this.email = email;
        this.roles = roles;
    }

    public User() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMovieFan() {
        return movieFan;
    }

    public void setMovieFan(String movieFan) {
        this.movieFan = movieFan;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
}