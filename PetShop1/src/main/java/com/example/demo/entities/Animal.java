package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "animais")
public class Animal {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nome;
	    private String especie;
	    private String raca;
	    private Double peso;
	    private int idade;
	    private String nomeDono;

	    public Animal() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getEspecie() {
	        return especie;
	    }

	    public void setEspecie(String especie) {
	        this.especie = especie;
	    }

	    public String getRaca() {
	        return raca;
	    }

	    public void setRaca(String raca) {
	        this.raca = raca;
	    }

	    public Double getPeso() {
	        return peso;
	    }

	    public void setPeso(Double peso) {
	        this.peso = peso;
	    }

	    public int getIdade() {
	        return idade;
	    }

	    public void setIdade(int idade) {
	        this.idade = idade;
	    }

	    public String getNomeDono() {
	        return nomeDono;
	    }

	    public void setNomeDono(String nomeDono) {
	        this.nomeDono = nomeDono;
	    }
	}



