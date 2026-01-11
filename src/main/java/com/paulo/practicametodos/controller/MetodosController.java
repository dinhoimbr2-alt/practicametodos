package com.paulo.practicametodos.controller;

import com.paulo.practicametodos.entity.MetodoEntity;
import com.paulo.practicametodos.service.MetodoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pepitos")
public class MetodosController {

    private final MetodoService metodoService;

    public MetodosController(MetodoService metodoService) {
        this.metodoService = metodoService;
    }

    @PostMapping
    public MetodoEntity create(@RequestBody MetodoEntity metodoEntity){
        return metodoService.create(metodoEntity);
    }
    @GetMapping
    public Iterable<MetodoEntity> getAll() {
        return metodoService.findAll();
    }






}
