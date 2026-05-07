/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.negocio.api.controller;

import com.negocio.api.model.Servicio;
import com.negocio.api.repository.ServicioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicios")
@CrossOrigin("*")
public class ServicioController {

    @Autowired
    private ServicioRepository repo;

    @GetMapping
    public List<Servicio> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Servicio guardar(@RequestBody Servicio servicio) {
        return repo.save(servicio);
    }

    @PutMapping("/{id}")
    public Servicio actualizar(
            @PathVariable Integer id,
            @RequestBody Servicio servicio) {

        servicio.setId(id);

        return repo.save(servicio);
    }
}
