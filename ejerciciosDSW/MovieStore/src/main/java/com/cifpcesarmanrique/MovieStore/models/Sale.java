package com.cifpcesarmanrique.MovieStore.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

@Entity
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Min(value = 1, message = "El número mínimo de unidades es 1")
    @Max(value = 5, message = "El número máximo de unidades es 5")
    private int units;

    // movieFan del comercial que realiza la venta (puede ser null)
    private String comercial;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "movie_id",          // nombre real de la FK en la tabla hija
            referencedColumnName = "id" // PK real en la tabla padre
    )
    private Movie movie;

    public Sale() {
    }

    // Ganancia de la venta: unidades x precio de la película
    public BigDecimal getProfit() {
        return movie.getPrice().multiply(BigDecimal.valueOf(units));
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
