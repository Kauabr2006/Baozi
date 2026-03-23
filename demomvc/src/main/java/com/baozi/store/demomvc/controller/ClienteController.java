//Cliente Controller

package com.baozi.store.demomvc.controller;

import org.springframework.web.bind.annotation.*;

import com.baozi.store.demomvc.model.Cliente;
import com.baozi.store.demomvc.repository.ClienteRepository;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository 
    repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    @GetMapping
    public List<Cliente> lista() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente lista(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
