package com.taize.todolist.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TarefaController {

    @GetMapping("/")
    public String home() {
        return "API ToDo List está rodando 🚀";
    }
}

