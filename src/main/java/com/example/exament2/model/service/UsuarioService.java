package com.example.exament2.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exament2.model.entity.Usuario;
import com.example.exament2.model.repository.IUsuarioDao;

@Service

public class UsuarioService implements IUsuarioService{
    @Autowired
    private IUsuarioDao usuarioDao;

    @Override
    public List<Usuario>cargarUsuarios(){
        return (List<Usuario>) usuarioDao.findAll();
    }

}
