//Produto Repository

package com.baozi.store.demomvc.repository;

	import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.demomvc.model.Produto;

	public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	}	
	
