package triangulo;

import ponto.Ponto;
import ponto.PontoGr;
import reta.RetaGr;

import java.awt.Color;
import java.awt.Graphics;

public class TrianguloGr extends Triangulo {
    Color corTriangulo = Color.BLACK; // cor do reta.Reta
    String nomeTriangulo = ""; // nome do reta.Reta
    Color corNomeTriangulo  = Color.BLACK; // cor do nome (string) do reta.Reta
    int diametro = 1; // diametro do reta.Reta, default = 1
 
    // Construtores
    /**
     * reta.RetaGr Constructor
     *
     * @param Ponto p1
     * @param Ponto p2
     */
    TrianguloGr(Ponto p1, Ponto p2, Ponto p3){
        super(p1, p2, p3);
        setCorTriangulo(Color.black);     
        setCorNomeTriangulo(Color.black);     
        setNomeTriangulo("");     
    }

    /**
     * reta.RetaGr Constructor
     *
     * @param x int coordenada x do reta.Reta
     * @param y int coordenada Y do reta.Reta
     * @param cor int cor do reta.Reta
     */
    TrianguloGr(Ponto p1, Ponto p2,Ponto p3, Color cor){
        super(p1, p2,p3);
        setCorTriangulo(cor);     
        setCorNomeTriangulo(cor);     
        setNomeTriangulo("");     
    }

    /**
     * Constroi um reta.Reta do ponto p1 ao p2 e com os atributos
     * 
     * @param Ponto p1
     * @param Ponto p2

     * @param corReta corReta do reta.Reta a ser construido
     * @param diametro diametro do reta.Reta
     */
    public TrianguloGr(Ponto p1, Ponto p2,Ponto p3, Color corTriangulo, int diametro){
        this(p1, p2, p3, corTriangulo);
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
    public TrianguloGr(Ponto p1, Ponto p2,Ponto p3, Color corTriangulo, String nomeTriangulo, int diametro){
        this(p1, p2,p3, corTriangulo, diametro);
        setNomeTriangulo(nomeTriangulo);
    }
    /**
     * reta.RetaGr Constructor
     *
     * @param x int coordenada x do reta.Reta
     * @param y int coordenada Y do reta.Reta
     * @param cor int cor do reta.Reta
     * @param str String nome do reta.Reta
     */
    TrianguloGr(Ponto p1, Ponto p2, Ponto p3, Color cor, String str){
        super(p1, p2, p3);
        setCorTriangulo(cor);     
        setCorNomeTriangulo(Color.black);     
        setNomeTriangulo(str);     
    }

    /**
     * reta.RetaGr Constructor
     *
     * @param p2d reta.RetaGr
     * @param cor int cor do reta.Reta
     
    triangulo.TrianguloGr(reta.RetaGr p2d, Color cor){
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
    public Color getCorTriangulo() {
        return corTriangulo;
    }

    /**
     * @param corReta the corReta to set
     */
    public void setCorTriangulo(Color corTriangulo) {
        this.corTriangulo = corTriangulo;
    }

    /**
     * @return the nomeReta
     */
    public String getNomeTriangulo() {
        return nomeTriangulo;
    }

    /**
     * @param nomeReta the nomeReta to set
     */
    public void setNomeTriangulo(String nomeTriangulo) {
        this.nomeTriangulo = nomeTriangulo;
    }

    /**
     * @return the corNomeReta
     */
    public Color getCorNomeTriangulo() {
        return corNomeTriangulo;
    }

    /**
     * @param corNomeReta the corNomeReta to set
     */
    public void setCorNomeTriangulo(Color corNomeTriangulo) {
        this.corNomeTriangulo = corNomeTriangulo;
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
    public void desenharTriangulo(Graphics g){
        double m = calcularM();
        double b = calcularB();
        
        double x1,x2,x3; // x1 vai ser o maior
        double y1,y2,y3; // y1 vai ser o maior
        
        x1 = getP1().getX();
        x2 = getP2().getX();
        x3 = getP3().getX();
        y1 = getP1().getY();
        y2 = getP2().getY();
        y3 = getP3().getY();
        
        //garantir que sao tres pontos diferentes
        boolean P1difP2;
        boolean P1difP3;
        boolean P2difP3;
        if( x1 != x2 || y1 != y2){
            P1difP2 = true;
        }else P1difP2 = false;
        
        if( x1 != x3 || y1 != y3){
            P1difP3 = true;
        }else P1difP3 = false;
        
        if( x2 != x3 || y2 != y3){
            P2difP3 = true;
        }else P2difP3 = false;
        
        if(P1difP2 && P1difP3 && P2difP3){
            RetaGr r;
            r = new RetaGr(getP1(),getP2(), corTriangulo, diametro);
            r.desenharReta(g);
            r = new RetaGr(getP1(),getP3(), corTriangulo, diametro);
            r.desenharReta(g);
            r = new RetaGr(getP3(),getP2(), corTriangulo, diametro);
            r.desenharReta(g);
        }
    }
}
