package com.cifpcesarmanrique.MovieStore.interfaces;

import com.cifpcesarmanrique.MovieStore.models.Sale;
import jakarta.validation.Valid;

public interface ISaleService {
    Sale create(@Valid Sale sale);
}
