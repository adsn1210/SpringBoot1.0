


//CONTROLLER USADO PARA EL API REST
package com.example.Proyecto1SpringBoot.controller;

import com.example.Proyecto1SpringBoot.entity.Cliente;
import com.example.Proyecto1SpringBoot.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@org.springframework.web.bind.annotation.RestController
//URL DE POSTMAN http://localhost:8080/clientes
@RequestMapping("/clientes")
public class RestController {

    private final ClienteService clienteService;

    public RestController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @PostMapping
    public Cliente saveCliente(@RequestBody Cliente cliente) {
        return clienteService.saveCliente(cliente);
    }



    @DeleteMapping("/{id}")
    public void deleteCliente(@PathVariable("id")Long id){
        clienteService.deleteCliente(id);
    }

    @GetMapping("/{id}")
    public Optional<Cliente> getClienteById(@PathVariable("id")Long id){
         return clienteService.getClienteById(id);
    }

    @PutMapping("/{id}")
    public Cliente updateCliente(@PathVariable("id")Long id, @RequestBody Cliente cliente){
        return clienteService.updateCliente(id, cliente);
    }
}
