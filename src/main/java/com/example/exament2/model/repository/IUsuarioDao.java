package com.example.exament2.model.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.exament2.model.entity.Usuario;

public interface IUsuarioDao extends CrudRepository<Usuario,Integer> {

}
