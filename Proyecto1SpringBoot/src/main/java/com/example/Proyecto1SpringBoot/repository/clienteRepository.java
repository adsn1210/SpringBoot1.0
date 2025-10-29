package com.example.Proyecto1SpringBoot.repository;

/*
* JpaRepository te da acceso a todos los métodos de base de datos sin escribir SQL:

findAll() → listar todos los clientes

findById(id) → buscar un cliente por su id

save(cliente) → guardar o editar

deleteById(id) → borrar por id
*
* */

import com.example.Proyecto1SpringBoot.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//Capa de acceso a datos, tiene relacion directa con la DB
@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long> {


}
