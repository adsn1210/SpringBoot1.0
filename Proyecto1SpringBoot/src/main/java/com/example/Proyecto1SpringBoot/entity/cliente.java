package com.example.Proyecto1SpringBoot.entity;
//1ºPaso, creamos la Entidad Cliente, y le decimos que es una entidad con @Entity
//2ºPaso, le decimos que la tabla se llama cliente con @Table(name = "cliente")
//3ºPaso, le decimos que la id es la primary key con @Id y que se autoincrementa con @GeneratedValue(strategy = GenerationType.IDENTITY)

import jakarta.persistence.*;

//Define que es una Entidad
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id//Le decimos que es la PK y que sea AutoIncrement
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;
    private String apellido;
    private String numeroTelefono;

    public Cliente(){

    }

    //Getter y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }
}
