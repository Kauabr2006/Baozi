//produto Controller

package com.baozi.store.demomvc.controller;

import org.springframework.web.bind.annotation.*;

import com.baozi.store.demomvc.model.Produto;
import com.baozi.store.demomvc.repository.ProdutoRepository;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository 
    repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Produto cria(@RequestBody Produto produto) {
        return repository.save(produto);
    }

    @GetMapping
    public List<Produto> lista() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Produto busca(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void apaga(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
