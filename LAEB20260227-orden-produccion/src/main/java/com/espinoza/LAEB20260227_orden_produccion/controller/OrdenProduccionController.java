package com.espinoza.LAEB20260227_orden_produccion.controller;

import com.espinoza.LAEB20260227_orden_produccion.entity.OrdenProduccion;
import com.espinoza.LAEB20260227_orden_produccion.repository.OrdenProduccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenProduccionController {

    @Autowired
    private OrdenProduccionRepository repository;

    @PostMapping
    public OrdenProduccion crear(@RequestBody OrdenProduccion orden) { return repository.save(orden); }

    @GetMapping
    public List<OrdenProduccion> listar() { return repository.findAll(); }

    @GetMapping("/{id}")
    public OrdenProduccion obtenerPorId(@PathVariable Long id) { return repository.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public OrdenProduccion actualizar(@PathVariable Long id, @RequestBody OrdenProduccion orden) {
        orden.setId(id);
        return repository.save(orden);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { repository.deleteById(id); }
}
