package org.emanoel.baozistore.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.emanoel.baozistore.model.Pedido;
import org.emanoel.baozistore.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;


    @RestController
    @RequestMapping("/pedidos")
    public class PedidoController{
        private final PedidoRepository pedidoRepository;

        public PedidoController(PedidoRepository pedidoRepository){
            this.pedidoRepository = pedidoRepository;
           }
           @PostMapping
            public Pedido criar(@RequestBody Pedido pedido){
            return pedidoRepository.save(pedido);
           }
           @GetMapping
           public List<Pedido> listar (){
            return pedidoRepository.findAll();
           }
        @GetMapping("/{id}")
        public ResponseEntity<Pedido> resultado(@PathVariable Long id) {
            Optional<Pedido> pedido = pedidoRepository.findById(id);
            if (pedido.isPresent()) {
                return ResponseEntity.ok(pedido.get());
            }
            return ResponseEntity.notFound().build();


        }
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deletar(@PathVariable Long id) {
            if (!pedidoRepository.existsById(id)) {
                return ResponseEntity.notFound().build();

            }
            pedidoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        }


