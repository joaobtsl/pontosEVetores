package retangulo;

import ponto.Ponto;
import ponto.PontoGr;
import reta.RetaGr;

import java.awt.Color;
import java.awt.Graphics;

public class RetanguloGr extends Retangulo {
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
    RetanguloGr(Ponto p1, Ponto p2){
        super(p1, p2);
        setCorRetangulo(Color.black);     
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
    RetanguloGr(Ponto p1, Ponto p2, Color cor){
        super(p1, p2);
        setCorRetangulo(cor);     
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
    public RetanguloGr(Ponto p1, Ponto p2, Color corReta, int diametro){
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
    public RetanguloGr(Ponto p1, Ponto p2, Color corReta, String nomeReta, int diametro){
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
    RetanguloGr(Ponto p1, Ponto p2, Color cor, String str){
        super(p1, p2);
        setCorRetangulo(cor);     
        setCorNomeReta(Color.black);     
        setNomeReta(str);     
    }

    /**
     * reta.RetaGr Constructor
     *
     * @param p2d reta.RetaGr
     * @param cor int cor do reta.Reta
     
    Retangulo.RetanguloGr(reta.RetaGr p2d, Color cor){
        super(p2d);     
        setCorReta(cor);     
        setCorNomeReta(Color.black);     
        setNomeReta("");     
    }
    */
   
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
    public Color getCorRetangulo() {
        return corReta;
    }

    /**
     * @param corReta the corReta to set
     */
    public void setCorRetangulo(Color corReta) {
        this.corReta = corReta;
    }

    /**
     * @return the nomeReta
     */
    public String getNomeRetangulo() {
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
    public void desenharRetangulo(Graphics g) {
        
        double m = calcularM();
        double b = calcularB();
        
        double x1,x2; // x1 vai ser o maior
        double y1,y2; // y1 vai ser o maior
        
        double x3, x4;
        double y3, y4;
        
        x1 = getP1().getX();
        x2 = getP2().getX();

        y1 = getP1().getY();
        y2 = getP2().getY();
        
        x3 = x2;
        x4 = x1;
        
        y3 = y1;
        y4 = y2;
        
        Ponto P3 = new Ponto(x3, y3);
        Ponto P4 = new Ponto(x4, y4);

        
        //garantir que sao dois pontos diferentes
        boolean P1difP2;

        if( x1 != x2 || y1 != y2){
            P1difP2 = true;
        }else P1difP2 = false;
        
        
        if(P1difP2){
            RetaGr r;
            r = new RetaGr(getP1(),P4, corReta, diametro);
            r.desenharReta(g);
            r = new RetaGr(getP1(), P3, corReta, diametro);
            r.desenharReta(g);
            r = new RetaGr(getP2(), P3, corReta, diametro);
            r.desenharReta(g);
            r = new RetaGr(getP2(), P4, corReta, diametro);
            r.desenharReta(g);
        }
    }
}
