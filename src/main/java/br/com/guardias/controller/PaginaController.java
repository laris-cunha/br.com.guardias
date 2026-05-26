package br.com.guardias.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.com.guardias.Model.EventosModel;
import br.com.guardias.repository.EventosRepository;
@Controller
public class PaginaController {

    @Autowired
    private EventosRepository repository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("lista", repository.findAll());
        return "index";
    }
    
    @GetMapping("/sobrenos")
    public String sobrenos() {
        return "sobrenos";
    }

    @GetMapping("/galeria")
    public String galeria() {
        return "galeria";
    }

    @GetMapping("/blog")
    public String blog() {
        return "blog";
    }

    @PostMapping("/salvar")
    @ResponseBody
    public String salvar(@ModelAttribute EventosModel evento) {
        repository.save(evento);
        return "Evento salvo com sucesso!";
    }
}