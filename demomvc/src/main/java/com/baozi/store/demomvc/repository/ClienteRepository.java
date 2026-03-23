//Cliente Repository

package com.baozi.store.demomvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.demomvc.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
