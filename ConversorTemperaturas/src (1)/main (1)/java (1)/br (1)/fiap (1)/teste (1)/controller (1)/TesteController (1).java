package br.fiap.teste.controller;

import br.fiap.teste.service.ConversorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TesteController {

    /*@PostMapping("/saudar")
    public String saudar(@RequestParam String nome, Model model){
        model.addAttribute("nome",nome);
        return "index";
    }*/

    private ConversorService service;

    public TesteController(ConversorService service){
        this.service = service;
    }

    @PostMapping("/conversor")
    public String conversor(@RequestParam double celsius, Model model){
        model.addAttribute("fahrenheit",service.converterParaFahrenheit(celsius));
        return "index";
    }

}
