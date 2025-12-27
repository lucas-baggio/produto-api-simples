package com.estudo.estudo_maven.services;

import com.estudo.estudo_maven.entities.Produto;
import com.estudo.estudo_maven.records.ProdutoRecord;
import com.estudo.estudo_maven.repositories.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Produto salvarProduto(ProdutoRecord dto) {
        Produto produto = new Produto(null, dto.nome(), dto.preco());
        return repository.save(produto);
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }
}
