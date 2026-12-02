package com.example.demo;

import com.example.demo.domain.modelo.Algo;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/primer")
public class PrimerMapping {


    @RequestMapping
    public String mostrarPagina(Model model) {
        model.addAttribute("titulo", "Pantalla de index");
        return "primero";
    }

    @RequestMapping("/uno")
    public Algo mostrarUno(){
        return new Algo(1,1,"Paralelepipedo","Un paralelepipedo es un poliedro de seis caras que son paralelogramos.");
    }

    @RequestMapping("/varios")
    public List<Algo> mostrarVarios(){
        return List.of(new Algo(1,1,"Paralelepipedo","Un paralelepipedo es un poliedro de seis caras que son paralelogramos."),new Algo(2,2,"Madagascar","Madagascar es un país de África oriental."),new Algo(3,3,"Nenufar","El nenufar es una planta acuática."),new Algo(4,4,"Clerigo","Un clerigo es un miembro de la Iglesia."));
    }




}