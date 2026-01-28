package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Animal;
import com.example.demo.repositories.AnimalRepositorie;
@Service
public class AnimalService {

	    @Autowired
	    private AnimalRepositorie repository;

	    public Animal salvar(Animal animal) {
	        return repository.save(animal);
	    }

	    public List<Animal> listarTodos() {
	        return repository.findAll();
	    }

	    public Animal buscarPorId(Long id) {
	        return repository.findById(id).orElse(null);
	    }

	    public void deletar(Long id) {
	        repository.deleteById(id);
	    }
	}

