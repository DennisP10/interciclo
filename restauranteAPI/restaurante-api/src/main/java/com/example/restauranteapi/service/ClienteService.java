package com.example.restauranteapi.service;

import com.example.restauranteapi.model.Cliente;
import com.example.restauranteapi.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> findAll() { return repository.findAll(); }
    public Cliente findById(Long id) { return repository.findById(id).orElse(null); }
    public Cliente save(Cliente c) { return repository.save(c); }
    public void delete(Long id) { repository.deleteById(id); }
}
