package com.example.Proyecto1SpringBoot.controller;

import com.example.Proyecto1SpringBoot.entity.Cliente;
import com.example.Proyecto1SpringBoot.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
//URL http://localhost:8080/web/clientes en el Navegador
@RequestMapping("/web/clientes")
public class VistaController {

    //Forma de Inyectar el ClienteService
    private final ClienteService clienteService;

    public VistaController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    //Peticion de Tipo get -> con URL , desde donde la estan Llamando
    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteService.getAllClientes());
        return "index"; // templates/index.html
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("cliente", new Cliente()); // ← singular
        return "crear"; // templates/crear.html
    }

    @PostMapping
    public String guardarCliente(@ModelAttribute Cliente cliente) {
        clienteService.saveCliente(cliente);
        return "redirect:/web/clientes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", clienteService.getClienteById(id).orElse(null)); // ← singular
        return "editar";
    }

    @PostMapping("/editar/{id}")
    public String actualizarCliente(@PathVariable Long id, @ModelAttribute Cliente cliente) {
        clienteService.updateCliente(id, cliente);
        return "redirect:/web/clientes";
    }

    @GetMapping("/ver/{id}")
    public String verCliente(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", clienteService.getClienteById(id).orElse(null));
        return "ver";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return "redirect:/web/clientes";
    }
}
