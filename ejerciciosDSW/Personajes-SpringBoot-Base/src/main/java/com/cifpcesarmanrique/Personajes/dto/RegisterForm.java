package com.cifpcesarmanrique.Personajes.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterForm {
    @NotBlank(message = "Este campo no puede estar en blanco")
    @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
    private String username;

    @NotBlank(message = "Este campo no puede estar en blanco")
    @Email(message = "El email no tiene un formato válido")
    @Size(max = 120, message = "El email no puede superar los 120 caracteres")
    private String email;

    @NotBlank(message = "Este campo no puede estar en blanco")
    @Size(min = 5, max = 100, message = "La clave ha de tener al menos 5 caracteres")
    private String password;

    @NotBlank(message = "Este campo no puede estar en blanco")
    @Size(max = 60, message = "El país no puede superar los 60 caracteres")
    private String country;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
