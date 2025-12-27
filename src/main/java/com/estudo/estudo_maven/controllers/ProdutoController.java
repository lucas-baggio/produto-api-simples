package com.estudo.estudo_maven.controllers;

import com.estudo.estudo_maven.entities.Produto;
import com.estudo.estudo_maven.records.ProdutoRecord;
import com.estudo.estudo_maven.services.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Produto> create(@RequestBody ProdutoRecord dados) {
        Produto produto = service.salvarProduto(dados);
        return ResponseEntity.ok(produto);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> list() {
        List<Produto> produtos = service.listarTodos();
        return ResponseEntity.ok(produtos);
    }
}
