//Pedido controller

package com.baozi.store.demomvc.controller;

import org.springframework.web.bind.annotation.*;

import com.baozi.store.demomvc.model.Pedido;
import com.baozi.store.demomvc.repository.PedidoRepository;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository 
    repository;

    public PedidoController(PedidoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Pedido cria(@RequestBody Pedido pedido) {
        return repository.save(pedido);
    }

    @GetMapping
    public List<Pedido> lista() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido busca(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void apaga(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
