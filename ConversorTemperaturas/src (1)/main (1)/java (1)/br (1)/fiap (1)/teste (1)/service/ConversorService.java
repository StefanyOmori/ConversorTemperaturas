package br.fiap.teste.service;

import org.springframework.stereotype.Service;

@Service
public class ConversorService {
    public double converterParaFahrenheit(double celsius){
        double fahrenheit = celsius*9/5+32;
        return fahrenheit;
    }

}
