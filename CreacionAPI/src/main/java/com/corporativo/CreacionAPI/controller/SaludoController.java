package com.corporativo.CreacionAPI.controller;

import com.corporativo.CreacionAPI.model.Saludo;
import com.corporativo.CreacionAPI.repository.SaludoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/saludos")
public class SaludoController {

    @Autowired
    private SaludoRepository repository;

    @GetMapping
    public List<Saludo> obtenerSaludos() {
        return repository.findAll();
    }

    @PostMapping
    public Saludo crearSaludo(@RequestBody Saludo nuevoSaludo) {
        return repository.save(nuevoSaludo);
    }

    @PutMapping("/{id}")
    public Saludo actualizarSaludo(@PathVariable Long id, @RequestBody Saludo saludoActualizado) {
        Optional<Saludo> saludoExistente = repository.findById(id);
        if (saludoExistente.isPresent()) {
            Saludo saludo = saludoExistente.get();
            saludo.setMensaje(saludoActualizado.getMensaje());
            return repository.save(saludo);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminarSaludo(@PathVariable Long id) {
        repository.deleteById(id);
        return "Saludo con ID " + id + " eliminado.";
    }
}