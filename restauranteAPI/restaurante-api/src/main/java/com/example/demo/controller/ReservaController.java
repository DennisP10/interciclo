package com.example.demo.controller;

import com.example.demo.entity.Reserva;
import com.example.demo.service.ReservaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {
    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Reserva> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Reserva getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Reserva create(@RequestBody Reserva reserva) {
        return service.save(reserva);
    }

    @PutMapping("/{id}")
    public Reserva update(@PathVariable Long id, @RequestBody Reserva reserva) {
        return service.update(id, reserva);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
