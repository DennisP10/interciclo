package com.example.demo.service;

import com.example.demo.entity.Mesa;
import com.example.demo.repository.MesaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesaService {
    private final MesaRepository repository;

    public MesaService(MesaRepository repository) {
        this.repository = repository;
    }

    public List<Mesa> getAll() {
        return repository.findAll();
    }

    public Mesa getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));
    }

    public Mesa save(Mesa mesa) {
        if (repository.existsByNumero(mesa.getNumero())) {
            throw new RuntimeException("Número de mesa ya registrado");
        }
        return repository.save(mesa);
    }

    public Mesa update(Long id, Mesa mesa) {
        Mesa existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));
        existing.setNumero(mesa.getNumero());
        existing.setCapacidad(mesa.getCapacidad());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
