package com.cifpcesarmanrique.MovieStore.services;

import com.cifpcesarmanrique.MovieStore.exceptions.MovieNotFoundException;
import com.cifpcesarmanrique.MovieStore.interfaces.IMovieService;
import com.cifpcesarmanrique.MovieStore.models.Movie;
import com.cifpcesarmanrique.MovieStore.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService implements IMovieService {
    @Autowired
    private MovieRepository mr;

    @Override
    public List<Movie> findAll() {
        return mr.findAllByOrderByTitleAsc();
    }

    @Override
    public Movie getMovie(int id) throws MovieNotFoundException {
        return mr.findById(id).orElseThrow(() -> new MovieNotFoundException("Movie not found"));
    }
}
