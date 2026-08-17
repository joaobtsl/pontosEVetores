package triangulo;

import ponto.Ponto;
import ponto.PontoGr;

import java.awt.*;

/**
 * Contem metodos para desenhar a reta.
 * 
 * @author João B. da Costa
 * @version 20260803
 */
public class FiguraTriangulos {
    /**
     * desenharRetas - desenha retas entre dois pontos
     * @param g Graphics - contem funcoes graficas de biblioteca
     * @param p1 ponto.Ponto p1
     * @param p2 ponto.Ponto p2
     * @param nome String nome do ponto
     * @param diametro int diametro do ponto
     */
    public static void desenharTriangulo(Graphics g, Ponto p1, Ponto p2, Ponto p3, String nome, int diametro){
            Color cor = new Color((int) (Math.random() * 256),  
                    (int) (Math.random() * 256),  
                    (int) (Math.random() * 256));
                    
            TrianguloGr p = new TrianguloGr(p1, p2,p3, cor, nome, diametro);
            p.desenharTriangulo(g);
    }
}
