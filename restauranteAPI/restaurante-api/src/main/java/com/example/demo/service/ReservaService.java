package com.example.demo.service;

import com.example.demo.entity.Reserva;
import com.example.demo.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public List<Reserva> getAll() {
        return repository.findAll();
    }

    public Reserva getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public Reserva save(Reserva reserva) {
        return repository.save(reserva);
    }

    public Reserva update(Long id, Reserva reserva) {
        Reserva existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
        existing.setCliente(reserva.getCliente());
        existing.setMesa(reserva.getMesa());
        existing.setFechaHora(reserva.getFechaHora());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
