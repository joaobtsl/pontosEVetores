package circulo;

import ponto.Ponto;
import ponto.PontoGr;

import java.awt.Color;
import java.awt.Graphics;

public class CirculoGr extends Circulo {
    Color corCirculo = Color.BLACK; // cor do circulo.Circulo
    String nomeCirculo = ""; // nome do circulo.Circulo
    Color corNomeCirculo  = Color.BLACK; // cor do nome (string) do circulo.Circulo
    int diametro = 1; // diametro do circulo.Circulo, default = 1
 
    // Construtores
    
    /**
     * circulo.CirculoGr Constructor
     *
     * @param ponto.Ponto p1
     * @param ponto.Ponto p2
     */
    /*
    circulo.CirculoGr(ponto.Ponto p1, ponto.Ponto p2){
        super(p1, p2);
        setCorCirculo(Color.black);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }*/

    /**
     * circulo.CirculoGr Constructor
     *
     * @param x int coordenada x do circulo.Circulo
     * @param y int coordenada Y do circulo.Circulo
     * @param cor int cor do circulo.Circulo
     */
    /*
    circulo.CirculoGr(ponto.Ponto p1, ponto.Ponto p2, Color cor){
        super(p1, p2);
        setCorCirculo(cor);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }*/

    /**
     * Constroi um circulo.Circulo do ponto p1 ao p2 e com os atributos
     * 
     * @param ponto.Ponto p1
     * @param ponto.Ponto p2

     * @param corCirculo corCirculo do circulo.Circulo a ser construido
     * @param diametro diametro do circulo.Circulo
     */
    /*
    public circulo.CirculoGr(ponto.Ponto p1, ponto.Ponto p2, Color corCirculo, int diametro){
        this(p1, p2, corCirculo);
        setDiametro(diametro);
    }*/

    /**
     * Constroi um circulo.Circulo na posicao x, y e com os atributos
     * 
     * @param x coordenada x
     * @param y coordenada y
     * @param corCirculo corCirculo do circulo.Circulo a ser construido
     * @param nomeCirculo nome do circulo.Circulo
     * @param diametro diametro do circulo.Circulo
     */
    /*
    public circulo.CirculoGr(int xc, int yc, double raio, Color cor ,String  nome,int espessura){
        this((double)xc,yc,raio);
        setNomeCirculo(nomeCirculo);
    }*/
    /**
     * circulo.CirculoGr Constructor
     *
     * @param x int coordenada x do circulo.Circulo
     * @param y int coordenada Y do circulo.Circulo
     * @param cor int cor do circulo.Circulo
     * @param str String nome do circulo.Circulo
     */
    CirculoGr(Ponto pc, double raio, Color cor, String nome, int espessura){
        super(pc, raio);
        setCorCirculo(cor);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo(nome);
        setDiametro((espessura));
    }

    /**
     * circulo.CirculoGr Constructor
     *
     * @param p2d circulo.CirculoGr
     * @param cor int cor do circulo.Circulo
     */
    CirculoGr(CirculoGr p2d, Color cor){
        super(p2d);     
        setCorCirculo(cor);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }

    /**
     * circulo.CirculoGr Constructor
     *
     */
    /*circulo.CirculoGr(){
        //super();     
        setCorCirculo(Color.black);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }*/


    /**
     * @return the corCirculo
     */
    public Color getCorCirculo() {
        return corCirculo;
    }

    /**
     * @param corCirculo the corCirculo to set
     */
    public void setCorCirculo(Color corCirculo) {
        this.corCirculo = corCirculo;
    }

    /**
     * @return the nomeCirculo
     */
    public String getNomeCirculo() {
        return nomeCirculo;
    }

    /**
     * @param nomeCirculo the nomeCirculo to set
     */
    public void setNomeCirculo(String nomeCirculo) {
        this.nomeCirculo = nomeCirculo;
    }

    /**
     * @return the corNomeCirculo
     */
    public Color getCorNomeCirculo() {
        return corNomeCirculo;
    }

    /**
     * @param corNomeCirculo the corNomeCirculo to set
     */
    public void setCorNomeCirculo(Color corNomeCirculo) {
        this.corNomeCirculo = corNomeCirculo;
    }

    /**
     * @return the diametro
     */
    public int getDiametro() {
        return diametro;
    }

    /**
     * @param diametro the diametro to set
     */
    public void setDiametro(int diametro) {
        this.diametro = diametro;
    }


    /**
     * desenha um circulo.Circulo utilizando o oval
     * 
     * @param g contexto grafico
     */
    public void desenharCirculo(Graphics g){ 
        double theta;
        double x;
        double y;
        PontoGr ponto;
        for(theta = 0; theta <=2*Math.PI;theta = theta += 0.001){
            x = getPc().getX() + getRaio() * Math.cos(theta);
            y = getPc().getY() + getRaio() * Math.sin(theta);
            ponto = new PontoGr((int)x,(int)y, corCirculo, diametro);
            ponto.desenharPonto(g);     
        }
        
    }
    public void desenharSimetria(int x, int y, Graphics g){
        int h; int dtx;
        int k; int dty;    
                
        h = (int)getPc().getX();
        k = (int)getPc().getY();
        
        dtx = x - h;
        dty = y - k;
        
        desenharPonto(h + dtx, k + dty, g);
        desenharPonto(h + dty, k + dtx, g);
        desenharPonto(h - dty, k + dtx, g);
        desenharPonto(h - dtx, k + dty, g);
        desenharPonto(h - dtx, k - dty, g);
        desenharPonto(h - dty, k - dtx, g);
        desenharPonto(h + dty, k - dtx, g);
        desenharPonto(h + dtx, k - dty, g);             
        
    }
    
    public void desenharPonto(int x, int y, Graphics g){ 
        PontoGr ponto = new PontoGr((int)x,(int)y, corCirculo);             
        ponto.desenharPonto(g);        
    }
}
