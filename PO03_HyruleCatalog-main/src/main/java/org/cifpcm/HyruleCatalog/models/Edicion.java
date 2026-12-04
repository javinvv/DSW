package org.cifpcm.HyruleCatalog.models;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Range;

import java.util.List;

@Table(name = "Edicion")
@Entity
public class Edicion {

    @NotBlank(message = "la plataforma tiene que tener un valor")
    @Size(min=3, max=50, message = "La plataforma tiene que tener entre 3 y 50 caracteres")
    private String plataforma;

    @Range(min = 1970, max = 2030, message = "El lanzamiento ha de estar entre el año 1970 y el año 2030")
    private int lanzamiento;

    @ManyToOne
    private Category videojuego;

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getLanzamiento() {
        return lanzamiento;
    }

    public void setLanzamiento(int lanzamiento) {
        this.lanzamiento = lanzamiento;
    }

    public Category getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(Category videojuego) {
        this.videojuego = videojuego;
    }
}
