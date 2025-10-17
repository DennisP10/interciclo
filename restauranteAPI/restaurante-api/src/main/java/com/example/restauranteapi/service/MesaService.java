package com.example.restauranteapi.service;

import com.example.restauranteapi.model.Mesa;
import com.example.restauranteapi.repository.MesaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MesaService {
    private final MesaRepository repository;

    public MesaService(MesaRepository repository) { this.repository = repository; }

    public List<Mesa> findAll() { return repository.findAll(); }
    public Mesa findById(Long id) { return repository.findById(id).orElse(null); }
    public Mesa save(Mesa m) { return repository.save(m); }
    public void delete(Long id) { repository.deleteById(id); }
}
