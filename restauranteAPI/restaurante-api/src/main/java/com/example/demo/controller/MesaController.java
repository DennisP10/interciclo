package com.example.demo.controller;

import com.example.demo.entity.Mesa;
import com.example.demo.service.MesaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mesas")
public class MesaController {
    private final MesaService service;

    public MesaController(MesaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Mesa> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mesa getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Mesa create(@RequestBody Mesa mesa) {
        return service.save(mesa);
    }

    @PutMapping("/{id}")
    public Mesa update(@PathVariable Long id, @RequestBody Mesa mesa) {
        return service.update(id, mesa);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
