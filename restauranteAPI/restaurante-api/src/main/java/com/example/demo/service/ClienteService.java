package com.example.demo.service;

import com.example.demo.entity.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> getAll() {
        return repository.findAll();
    }

    public Optional<Cliente> getById(Long id) {
        return repository.findById(id);
    }

    public Cliente save(Cliente cliente) {
        if (repository.existsByCedula(cliente.getCedula())) {
            throw new RuntimeException("Cédula ya registrada");
        }
        return repository.save(cliente);
    }

    public Cliente update(Long id, Cliente cliente) {
        Cliente existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        existing.setNombre(cliente.getNombre());
        existing.setCedula(cliente.getCedula());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
