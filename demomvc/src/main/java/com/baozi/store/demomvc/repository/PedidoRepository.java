//Pedido Repository

package com.baozi.store.demomvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.demomvc.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
