package com.example.Proyecto1SpringBoot.service;


import com.example.Proyecto1SpringBoot.entity.Cliente;
import com.example.Proyecto1SpringBoot.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

//Capa de negocio, Tiene la Logica de negocio
@Service
public class ClienteService {
    @Autowired //inyecta el repositorio automaticamente.
    private ClienteRepository clienteRepository;

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> getClienteById(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente saveCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    public Cliente updateCliente(Long id, Cliente cliente) {
        // Buscar el cliente existente
        Cliente clienteExistente = clienteRepository.findById(id).orElse(null);

        // Si existe, actualiza sus campos
        if (clienteExistente != null) {
            clienteExistente.setNombre(cliente.getNombre());
            clienteExistente.setApellido(cliente.getApellido());
            clienteExistente.setNumeroTelefono(cliente.getNumeroTelefono());

            // Guardar los cambios en la base de datos
            return clienteRepository.save(clienteExistente);
        }

        // Si no existe, retorna null (podrías lanzar una excepción en producción)
        return null;
    }


}

