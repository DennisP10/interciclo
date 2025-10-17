package com.example.restauranteapi.controller;

import com.example.restauranteapi.model.Cliente;
import com.example.restauranteapi.service.ClienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteService service;

    public ClienteController(ClienteService service) { this.service = service; }

    @GetMapping public List<Cliente> getAll() { return service.findAll(); }
    @GetMapping("/{id}") public Cliente getById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Cliente create(@RequestBody Cliente c) { return service.save(c); }
    @PutMapping("/{id}") public Cliente update(@PathVariable Long id, @RequestBody Cliente c) { c.setId(id); return service.save(c); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
