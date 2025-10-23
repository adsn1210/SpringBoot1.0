package com.example.Proyecto1SpringBoot.entity;

import lombok.Data;

@Data
public class cliente {
    private Long id;
    private String nombre;
    private String apellido;
    private String numeroTelefono;
}