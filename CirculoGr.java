import java.awt.Color;
import java.awt.Graphics;

public class CirculoGr extends Circulo {
    Color corCirculo = Color.BLACK; // cor do Circulo
    String nomeCirculo = ""; // nome do Circulo
    Color corNomeCirculo  = Color.BLACK; // cor do nome (string) do Circulo  
    int diametro = 1; // diametro do Circulo, default = 1
 
    // Construtores
    
    /**
     * CirculoGr Constructor
     *
     * @param Ponto p1
     * @param Ponto p2
     */
    /*
    CirculoGr(Ponto p1, Ponto p2){
        super(p1, p2);
        setCorCirculo(Color.black);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }*/

    /**
     * CirculoGr Constructor
     *
     * @param x int coordenada x do Circulo
     * @param y int coordenada Y do Circulo
     * @param cor int cor do Circulo
     */
    /*
    CirculoGr(Ponto p1, Ponto p2, Color cor){
        super(p1, p2);
        setCorCirculo(cor);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }*/

    /**
     * Constroi um Circulo do ponto p1 ao p2 e com os atributos
     * 
     * @param Ponto p1
     * @param Ponto p2

     * @param corCirculo corCirculo do Circulo a ser construido
     * @param diametro diametro do Circulo
     */
    /*
    public CirculoGr(Ponto p1, Ponto p2, Color corCirculo, int diametro){
        this(p1, p2, corCirculo);
        setDiametro(diametro);
    }*/

    /**
     * Constroi um Circulo na posicao x, y e com os atributos
     * 
     * @param x coordenada x
     * @param y coordenada y
     * @param corCirculo corCirculo do Circulo a ser construido
     * @param nomeCirculo nome do Circulo
     * @param diametro diametro do Circulo
     */
    /*
    public CirculoGr(int xc, int yc, double raio, Color cor ,String  nome,int espessura){
        this((double)xc,yc,raio);
        setNomeCirculo(nomeCirculo);
    }*/
    /**
     * CirculoGr Constructor
     *
     * @param x int coordenada x do Circulo
     * @param y int coordenada Y do Circulo
     * @param cor int cor do Circulo
     * @param str String nome do Circulo
     */
    CirculoGr(Ponto pc,double raio,Color cor,String nome,int espessura){
        super(pc, raio);
        setCorCirculo(cor);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo(nome);     
    }

    /**
     * CirculoGr Constructor
     *
     * @param p2d CirculoGr
     * @param cor int cor do Circulo
     */
    CirculoGr(CirculoGr p2d, Color cor){
        super(p2d);     
        setCorCirculo(cor);     
        setCorNomeCirculo(Color.black);     
        setNomeCirculo("");     
    }

    /**
     * CirculoGr Constructor
     *
     */
    /*CirculoGr(){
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
     * desenha um Circulo utilizando o oval 
     * 
     * @param g contexto grafico
     */
    public void desenharCirculo(Graphics g){ 
        double theta;
        double x;
        double y;
        PontoGr ponto;
        for(theta = 0; theta <=360;theta = theta += 0.0425){
            x = getPc().getX() + getRaio() * Math.cos(theta);
            y = getPc().getY() + getRaio() * Math.sin(theta);
            ponto = new PontoGr((int)x,(int)y); 
            ponto.desenharPonto(g);     
        }
        
    }
}
