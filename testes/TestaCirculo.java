package testes;

import ponto.Ponto;
import circulo.Circulo;

public class TestaCirculo {

    public static void main(String[] args) {
        Ponto p = new Ponto(10, 20);
        Circulo c = new Circulo(p, 5);

        System.out.println(c);
    }
}