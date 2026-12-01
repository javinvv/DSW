package com.cifpcesarmanrique.MovieStore.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

@Entity
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    @NotNull
    @Range(min = 10, message = "El número mínimo de unidades es 10")
    private int units;

    private String comercial;

    @ManyToOne
    @JoinColumn(
            name = "movie_id",          // nombre real de la FK en la tabla hija
            referencedColumnName = "id" // PK real en la tabla padre (si no es "id")
    )
    private Movie movie;

    public Sale() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public String getComercial() {
        return comercial;
    }

    public void setComercial(String comercial) {
        this.comercial = comercial;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
