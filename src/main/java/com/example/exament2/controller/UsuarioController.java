package com.example.exament2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.exament2.model.service.IUsuarioService;

@Controller
@RequestMapping("/usuario")

public class UsuarioController {
    @Autowired
    private IUsuarioService usuarioService;
    @RequestMapping("/")
    public String inicio (Model model){
        model.addAttribute("listaUsuarios", usuarioService.cargarUsuarios());
        return "index";
    }

}
