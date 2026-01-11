package com.paulo.practicametodos.service;

import com.paulo.practicametodos.entity.MetodoEntity;
import com.paulo.practicametodos.repository.MetodoRepository;
import org.springframework.stereotype.Service;

@Service
public class MetodoService {

    private MetodoRepository repository;

    public MetodoService(MetodoRepository repository) {
        this.repository = repository;
    }

    public MetodoEntity create(MetodoEntity metodoEntity ){
        return  repository.save(metodoEntity);
    }
    public Iterable<MetodoEntity> findAll() {
        return repository.findAll();
    }
}
