package com.example.demo.Repository;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.model.Categoria;

public interface ICategoriaRepository extends CrudRepository<Categoria, Integer> {

}
