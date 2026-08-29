package reta;

import ponto.Ponto;

import java.awt.*;

/**
 * Contem metodos para desenhar a reta.
 * 
 * @author João B. da Costa
 * @version 20260803
 */
public class FiguraRetas {
    /**
     * desenharRetas - desenha retas entre dois pontos
     * @param g Graphics - contem funcoes graficas de biblioteca
     * @param p1 ponto.Ponto p1
     * @param p2 ponto.Ponto p2
     * @param nome String nome do ponto
     * @param diametro int diametro do ponto
     */
    public static void desenharReta(Graphics g,
                                    Ponto p1,
                                    Ponto p2,
                                    String nome,
                                    int diametro,
                                    Color cor) {
                    
            RetaGr p = new RetaGr(p1, p2, cor, nome, diametro);
            p.desenharReta(g);
            //p.desenharRetaLib(g);
    }
}
