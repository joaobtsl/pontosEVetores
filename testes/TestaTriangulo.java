package testes;

import ponto.Ponto;
import triangulo.Triangulo;

/**
 * Write a description of class testes.TestaPonto here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TestaTriangulo{
    public static void main(String args[]) {
        Ponto p1 = new Ponto(0,0);
        Ponto p2 = new Ponto(1, 1);
        Ponto p3 = new Ponto(2.0, 2.0);
        Ponto p4 = new Ponto(p3);
        Triangulo T = new Triangulo(p1,p2,p3);
        System.out.println("triangulo.Triangulo: " + T);
    }
}
