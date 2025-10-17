package com.example.restauranteapi.controller;

import com.example.restauranteapi.model.Reserva;
import com.example.restauranteapi.service.ReservaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {
    private final ReservaService service;

    public ReservaController(ReservaService service) { this.service = service; }

    @GetMapping public List<Reserva> getAll() { return service.findAll(); }
    @GetMapping("/{id}") public Reserva getById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Reserva create(@RequestBody Reserva r) { return service.save(r); }
    @PutMapping("/{id}") public Reserva update(@PathVariable Long id, @RequestBody Reserva r) { r.setId(id); return service.save(r); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
