package org.emanoel.baozistore.controller;

import java.util.Optional;
import org.emanoel.baozistore.model.Produto;
import org.emanoel.baozistore.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


    @RestController
    @RequestMapping("/produtos")
    public class ProdutoController {

        private final ProdutoRepository produtoRepository;

        public ProdutoController(ProdutoRepository produtoRepository) {
            this.produtoRepository = produtoRepository;
        }

        @PostMapping
        public Produto criar(@RequestBody Produto produto) {
            return produtoRepository.save(produto);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Produto> resultado(@PathVariable Long id) {

            Optional<Produto> produto = produtoRepository.findById(id);

            if (produto.isPresent()) {
                return ResponseEntity.ok(produto.get());

            }
            return ResponseEntity.notFound().build();
        }

        @GetMapping
        public List<Produto> listar() {
            return produtoRepository.findAll();
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deletar(@PathVariable Long id) {
            if (!produtoRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            produtoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        }




