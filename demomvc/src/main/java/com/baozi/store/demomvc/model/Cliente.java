//Cliente Model

package com.baozi.store.demomvc.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private LocalDate clienteVirou;

    public Long getId() { return id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public LocalDate getClienteDesde() { return clienteVirou; }
    public void setClienteDesde(LocalDate clienteVirou) { this.clienteVirou = clienteVirou; }
}