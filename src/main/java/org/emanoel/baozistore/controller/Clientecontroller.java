package org.emanoel.baozistore.controller;
import java.util.Optional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.emanoel.baozistore.model.Cliente;
import org.springframework.web.bind.annotation.*;
import org.emanoel.baozistore.repository.ClienteRepository;
import java.util.List;


@RestController
@RequestMapping("/clientes")
    public class Clientecontroller {
    private final ClienteRepository clienteRepository;

    public Clientecontroller(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }


    @GetMapping("/{id}")
    public ResponseEntity<Cliente> resultado(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        if (cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }
        return ResponseEntity.notFound().build();


    }

    //POST - Cadastrar cliente
    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }
    @GetMapping
    public List<Cliente> listar(){
        return clienteRepository.findAll();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
    if (!clienteRepository.existsById(id)) {
        return ResponseEntity.notFound().build();

    }
    clienteRepository.deleteById(id);
    return ResponseEntity.noContent().build();
   }

}