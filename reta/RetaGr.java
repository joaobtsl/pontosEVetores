package reta;

import ponto.Ponto;
import ponto.PontoGr;

import java.awt.Color;
import java.awt.Graphics;

public class RetaGr extends Reta {
    Color corReta = Color.BLACK; // cor do reta.Reta
    String nomeReta = ""; // nome do reta.Reta
    Color corNomeReta  = Color.BLACK; // cor do nome (string) do reta.Reta
    int diametro = 1; // diametro do reta.Reta, default = 1
 
    // Construtores
    /**
     * reta.RetaGr Constructor
     *
     * @param Ponto p1
     * @param Ponto p2
     */
    RetaGr(Ponto p1, Ponto p2){
        super(p1, p2);
        setCorReta(Color.black);     
        setCorNomeReta(Color.black);     
        setNomeReta("");     
    }

    /**
     * reta.RetaGr Constructor
     *
     * @param x int coordenada x do reta.Reta
     * @param y int coordenada Y do reta.Reta
     * @param cor int cor do reta.Reta
     */
    RetaGr(Ponto p1, Ponto p2, Color cor){
        super(p1, p2);
        setCorReta(cor);     
        setCorNomeReta(Color.black);     
        setNomeReta("");     
    }

    /**
     * Constroi um reta.Reta do ponto p1 ao p2 e com os atributos
     * 
     * @param Ponto p1
     * @param Ponto p2

     * @param corReta corReta do reta.Reta a ser construido
     * @param diametro diametro do reta.Reta
     */
    public RetaGr(Ponto p1, Ponto p2, Color corReta, int diametro){
        this(p1, p2, corReta);
        setDiametro(diametro);
    }

    /**
     * Constroi um reta.Reta na posicao x, y e com os atributos
     * 
     * @param x coordenada x
     * @param y coordenada y
     * @param corReta corReta do reta.Reta a ser construido
     * @param nomeReta nome do reta.Reta
     * @param diametro diametro do reta.Reta
     */
    public RetaGr(Ponto p1, Ponto p2, Color corReta, String nomeReta, int diametro){
        this(p1, p2, corReta, diametro);
        setNomeReta(nomeReta);
    }
    /**
     * reta.RetaGr Constructor
     *
     * @param x int coordenada x do reta.Reta
     * @param y int coordenada Y do reta.Reta
     * @param cor int cor do reta.Reta
     * @param str String nome do reta.Reta
     */
    RetaGr(Ponto p1, Ponto p2, Color cor, String str){
        super(p1, p2);
        setCorReta(cor);     
        setCorNomeReta(Color.black);     
        setNomeReta(str);     
    }

    /**
     * reta.RetaGr Constructor
     *
     * @param p2d reta.RetaGr
     * @param cor int cor do reta.Reta
     */
    RetaGr(RetaGr p2d, Color cor){
        super(p2d);     
        setCorReta(cor);     
        setCorNomeReta(Color.black);     
        setNomeReta("");     
    }

    /**
     * reta.RetaGr Constructor
     *
     */
    /*reta.RetaGr(){
        //super();     
        setCorReta(Color.black);     
        setCorNomeReta(Color.black);     
        setNomeReta("");     
    }*/


    /**
     * @return the corReta
     */
    public Color getCorReta() {
        return corReta;
    }

    /**
     * @param corReta the corReta to set
     */
    public void setCorReta(Color corReta) {
        this.corReta = corReta;
    }

    /**
     * @return the nomeReta
     */
    public String getNomeReta() {
        return nomeReta;
    }

    /**
     * @param nomeReta the nomeReta to set
     */
    public void setNomeReta(String nomeReta) {
        this.nomeReta = nomeReta;
    }

    /**
     * @return the corNomeReta
     */
    public Color getCorNomeReta() {
        return corNomeReta;
    }

    /**
     * @param corNomeReta the corNomeReta to set
     */
    public void setCorNomeReta(Color corNomeReta) {
        this.corNomeReta = corNomeReta;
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
     * desenha um reta.Reta utilizando o oval
     * 
     * @param g contexto grafico
     */
    public void desenharReta(Graphics g){
        double m = calcularM();
        double b = calcularB();
        
        double x1,x2; // x1 vai ser o maior
        double y1,y2; // y1 vai ser o maior
        double y;
        double x;
        
        x1 = getP1().getX();
        x2 = getP2().getX();
        y1 = getP1().getY();
        y2 = getP2().getY();
        
        if(x1 == x2){
            if(y1 < y2){ y2 = y1; y1 = getP2().getY();}
            
            PontoGr ponto;
            while(y1>=y2){                
                ponto = new PontoGr((int)x1, (int)y1, Color.BLACK, diametro);
                ponto.desenharPonto(g);
                y1--;
            }
        }
        else if(Math.abs(x1-x2) > Math.abs(y1-y2)){
            if(x1 < x2){ x2 = x1; x1 = getP2().getX();}
        
        
            PontoGr ponto;
            while(x1>=x2){
                y = m*x1 + b;
                ponto = new PontoGr((int)x1, (int)y, Color.BLACK, diametro);
                ponto.desenharPonto(g);            
                x1--;
            }
        }
        else{
            if(y1 < y2){ y2 = y1; y1 = getP2().getY();}
        
        
            PontoGr ponto;
            while(y1>=y2){
                x = (y1-b)/m;
                ponto = new PontoGr((int)x, (int)y1, Color.BLACK, diametro);
                ponto.desenharPonto(g);            
                y1--;
            }
        }       

        // desenha reta.Reta como um oval
        /*g.setColor(getCorReta());
        g.fillOval((int)getX() -(getDiametro()/2), (int)getY() - (getDiametro()/2), getDiametro(), getDiametro());

        // desenha nome do reta.Reta
        g.setColor(getCorNomeReta());
        g.drawString(getNomeReta(), (int)getX() + getDiametro(), (int)getY());*/
    }
    
    void desenharRetaLib(Graphics g){
        //Pega os pontos P1 e P2
        int x1,y1,x2,y2;
        x1 = (int)getP1().getX();
        x2 = (int)getP2().getX();
        y1 = (int)getP1().getY();
        y2 = (int)getP2().getY();
        g.drawLine(x1,y1,x2,y2);        
    }
}
