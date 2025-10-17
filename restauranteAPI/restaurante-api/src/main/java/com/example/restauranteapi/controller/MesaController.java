package com.example.restauranteapi.controller;

import com.example.restauranteapi.model.Mesa;
import com.example.restauranteapi.service.MesaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mesas")
public class MesaController {
    private final MesaService service;

    public MesaController(MesaService service) { this.service = service; }

    @GetMapping public List<Mesa> getAll() { return service.findAll(); }
    @GetMapping("/{id}") public Mesa getById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Mesa create(@RequestBody Mesa m) { return service.save(m); }
    @PutMapping("/{id}") public Mesa update(@PathVariable Long id, @RequestBody Mesa m) { m.setId(id); return service.save(m); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
