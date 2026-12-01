package com.cifpcesarmanrique.MovieStore.exceptions;

import com.cifpcesarmanrique.MovieStore.MovieStoreApplication;

public class MovieNotFoundException extends Exception{
    public MovieNotFoundException(String message){
        super(message);
    }
}
