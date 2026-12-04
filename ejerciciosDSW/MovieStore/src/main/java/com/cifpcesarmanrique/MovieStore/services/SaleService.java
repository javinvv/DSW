package com.cifpcesarmanrique.MovieStore.services;

import com.cifpcesarmanrique.MovieStore.interfaces.ISaleService;
import com.cifpcesarmanrique.MovieStore.models.Sale;
import com.cifpcesarmanrique.MovieStore.repositories.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SaleService implements ISaleService {
    @Autowired
    private SaleRepository sr;

    // Guarda la venta en la base de datos y la devuelve
    @Override
    public Sale create(Sale sale) {
        return sr.save(sale);
    }
}
