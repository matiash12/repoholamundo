package com.example.holamundo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1")
public class holaMundov1Controller {

  @GetMapping

  public String holaMundo() {

    return "Hola Mundo";

  }

  @PostMapping

  public String despedida() {

    return "despedida v1.1.0";

  }

}

