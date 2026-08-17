package circulo;

import ponto.Ponto;

import java.awt.*;

/**
 * Contem metodos para desenhar a reta.
 * 
 * @author João B. da Costa
 * @version 20260803
 */
public class FiguraCirculos {
    /**
     * desenharCirculos - desenha circulos entre dois pontos
     * @param g Graphics - contem funcoes graficas de biblioteca
     * @param p1 ponto.Ponto p1
     * @param p2 ponto.Ponto p2
     * @param nome String nome do ponto
     * @param diametro int diametro do ponto
     */
    public static void desenharCirculo(Graphics g, Ponto p1, Ponto p2, String nome, int espessura){            
            Color cor = new Color((int) (Math.random() * 256),  
                    (int) (Math.random() * 256),  
                    (int) (Math.random() * 256));
            double raio = Math.sqrt((p2.getX()-p1.getX())*(p2.getX()-p1.getX())+(p2.getY()-p1.getY())*(p2.getY()-p1.getY()));        
            CirculoGr p = new CirculoGr(p1, raio, cor, nome, espessura);
            p.desenharCirculo(g);
    }
}
