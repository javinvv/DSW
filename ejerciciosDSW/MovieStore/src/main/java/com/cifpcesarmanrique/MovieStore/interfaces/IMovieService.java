package com.cifpcesarmanrique.MovieStore.interfaces;

import com.cifpcesarmanrique.MovieStore.exceptions.MovieNotFoundException;
import com.cifpcesarmanrique.MovieStore.models.Movie;

import java.util.List;

public interface IMovieService {
    List<Movie> findAll();

    Movie getMovie(int id) throws MovieNotFoundException;
}
