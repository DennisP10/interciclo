package com.example.restauranteapi.service;

import com.example.restauranteapi.model.Reserva;
import com.example.restauranteapi.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) { this.repository = repository; }

    public List<Reserva> findAll() { return repository.findAll(); }
    public Reserva findById(Long id) { return repository.findById(id).orElse(null); }
    public Reserva save(Reserva r) { return repository.save(r); }
    public void delete(Long id) { repository.deleteById(id); }
}
