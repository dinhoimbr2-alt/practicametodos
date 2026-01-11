package com.paulo.practicametodos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class MetodoEntity {
    @Id
    @GeneratedValue()
    private Long id;
    private String nombre;
    private int edad;

    public MetodoEntity() {
    }

    public MetodoEntity(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public int getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
