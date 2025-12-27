package com.estudo.estudo_maven.repositories;


import com.estudo.estudo_maven.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
