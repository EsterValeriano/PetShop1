package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Animal;
import com.example.demo.services.AnimalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name="Animais",description="API Rest de Cadastro de Animaispara Petshop")
@RestController
@RequestMapping("/animais")
public class AnimalController {

	    @Autowired
	    private AnimalService service;

	    @PostMapping("/salvar")
	    @Operation(summary="Realiza o Cadastro de um Pet")
	    public Animal criar(@RequestBody Animal animal) {
	        return service.salvar(animal);
	    }

	    @GetMapping("/listar")
	    @Operation(summary="Lista todos os Pets")
	    public List<Animal> listar() {
	        return service.listarTodos();
	    }

	    @GetMapping("/listar/{id}")
	    @Operation(summary="Busca um Pet pelo ID")
	    public Animal buscar(@PathVariable Long id) {
	        return service.buscarPorId(id);
	    }

	    @DeleteMapping("/{id}")
	    @Operation(summary="Exclui um Pet")
	    public void deletar(@PathVariable Long id) {
	        service.deletar(id);
	    }
	}


