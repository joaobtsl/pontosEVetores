package ui;

import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;

import circulo.FiguraCirculos;
import ponto.FiguraPontos;
import ponto.Ponto;
import reta.FiguraRetas;
import triangulo.FiguraTriangulos;
import retangulo.FiguraRetangulos;


import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.util.ArrayList;

/**
 * Painel para desenhar primitivos graficos
 * 
 * @author Julio 
 * @version 20260803
 */
public class PainelDesenho extends JPanel implements MouseListener, MouseMotionListener {
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    JLabel msg;
    TiposPrimitivos tipo;
    int divisoes;
    int xMouse, yMouse;
    boolean primeiraVez = true;
    boolean segundaVez = false;
    boolean terceiraVez = false;
    boolean arrastado;
    Ponto p1;
    Ponto p2;
    Ponto p3;
    int raio;
    int nPto = 0;
    Figura ultimaFigura = null;
    Armazenador armazenador = new Armazenador();
    int espessura = 5;
    Color cor = Color.BLACK;
    ArrayList<Figura> figurasVisiveis = new ArrayList<>();

    /**
     * Construtor para objetos da classe PainelDesenho
     */
    public PainelDesenho(JLabel msg, TiposPrimitivos tipo, Armazenador armazenador) {
        this.tipo = tipo;
        this.msg = msg;
        this.armazenador = armazenador;
        //       this.setBackground(Color.black);
        this.addMouseListener(this); 
        this.addMouseMotionListener(this);

    }
    public void setTipo(TiposPrimitivos tipo){
        primeiraVez = true;
        segundaVez = false;
        terceiraVez = false;
        this.tipo = tipo;
    }

    public void setEspessura(int espessura) {
        this.espessura = espessura;
    }

    public void setCor(Color cor) {
        this.cor = cor;
    }

    public TiposPrimitivos getTipo(){
        return this.tipo;
    }

    /**
     * paintComponent - metodo para desenhar
     *
     * @param g A parameter
     */
    @Override
    public void paintComponent(Graphics g) {       
        
        super.paintComponent(g);        
        for (Figura figura : figurasVisiveis) {
            desenharFigura(g, figura);
        }

        if (!primeiraVez) {
            if(tipo == TiposPrimitivos.PONTO){
                FiguraPontos.desenharPonto(g, xMouse, yMouse, "p"+nPto, espessura, cor);
            }
            else if(tipo == TiposPrimitivos.RETA){
                p2 = new Ponto(xMouse, yMouse);
                FiguraRetas.desenharReta(g, p1, p2, "p"+nPto, espessura, cor);
            }
            else if(tipo == TiposPrimitivos.CIRCULO){
                p2 = new Ponto(xMouse, yMouse);
                FiguraCirculos.desenharCirculo(g, p1, p2, "", espessura, cor);
            }
            else if(tipo == TiposPrimitivos.TRIANGULO && terceiraVez){
                p3 = new Ponto(xMouse, yMouse);
                FiguraTriangulos.desenharTriangulo(g, p1, p2, p3, "p"+nPto, espessura, cor);
            }
            else if(tipo == TiposPrimitivos.RETANGULO){
                p2 = new Ponto(xMouse, yMouse);
                FiguraRetangulos.desenharRetangulo(g, p1, p2, "p"+nPto, espessura, cor);
            }
        }
    }

    // Capturando os Eventos com o mouse
    /**
     * Method mousePressed
     *
     * @param e MouseEvent - click do mouse
     */
    public void mousePressed(MouseEvent e) {
        if(tipo == TiposPrimitivos.PONTO){
            primeiraVez = false;
            xMouse = e.getX();
            yMouse = e.getY();
            nPto++;
            primeiraVez = true;

            Figura figura = new Figura(
                    1,
                    TiposPrimitivos.PONTO,
                    new Ponto(xMouse, yMouse),
                    espessura,
                    cor
            );

            armazenador.add(figura);
            figurasVisiveis.add(figura);
            repaint();
        }

        else if(tipo == TiposPrimitivos.RETA){
            xMouse = e.getX();
            yMouse = e.getY();

            if(primeiraVez){
                primeiraVez = false;
                p1 = new Ponto(xMouse, yMouse);
                repaint();
            }
            else{
                p2 = new Ponto(xMouse, yMouse);
                primeiraVez = true;

                Figura figura = new Figura(
                        2,
                        TiposPrimitivos.RETA,
                        p1,
                        p2,
                        espessura,
                        cor
                );

                armazenador.add(figura);
                figurasVisiveis.add(figura);
                repaint();
            }
        }
        else if(tipo == TiposPrimitivos.CIRCULO){
            xMouse = e.getX();
            yMouse = e.getY();

            if(primeiraVez){
                primeiraVez = false;
                p1 = new Ponto(xMouse, yMouse);
                repaint();
            }
            else{
                p2 = new Ponto(xMouse, yMouse);
                primeiraVez = true;

                Figura figura = new Figura(
                        2,
                        TiposPrimitivos.CIRCULO,
                        p1,
                        p2,
                        espessura,
                        cor
                );

                armazenador.add(figura);
                figurasVisiveis.add(figura);
                repaint();
            }
        }

        else if(tipo == TiposPrimitivos.TRIANGULO){
            xMouse = e.getX();
            yMouse = e.getY();

            if(primeiraVez){
                primeiraVez = false;
                p1 = new Ponto(xMouse, yMouse);
                segundaVez = true;
                repaint();
            }
            else if(segundaVez){
                segundaVez = false;
                terceiraVez = true;
                p2 = new Ponto(xMouse, yMouse);
                repaint();
            }
            else if(terceiraVez){
                p3 = new Ponto(xMouse, yMouse);
                terceiraVez = false;
                primeiraVez = true;
                nPto++;

                Figura figura = new Figura(
                        3,
                        TiposPrimitivos.TRIANGULO,
                        p1,
                        p2,
                        p3,
                        espessura,
                        cor
                );

                armazenador.add(figura);
                figurasVisiveis.add(figura);
                repaint();
            }
        }

        else if(tipo == TiposPrimitivos.RETANGULO){
            xMouse = e.getX();
            yMouse = e.getY();

            if(primeiraVez){
                primeiraVez = false;
                p1 = new Ponto(xMouse, yMouse);
                repaint();
            }
            else{
                p2 = new Ponto(xMouse, yMouse);
                primeiraVez = true;

                Figura figura = new Figura(
                        2,
                        TiposPrimitivos.RETANGULO,
                        p1,
                        p2,
                        espessura,
                        cor
                );

                armazenador.add(figura);
                figurasVisiveis.add(figura);
                repaint();
            }
        }
    }

    public void mouseReleased(MouseEvent e) { 
        if(arrastado){
            arrastado = false;
            if(tipo == TiposPrimitivos.RETA){
                
                if(!primeiraVez){
                    p2 = new Ponto(xMouse, yMouse);
                    if(ultimaFigura != null){
                        primeiraVez = true;
        
                        Figura figura = ultimaFigura;
                        figurasVisiveis.remove(ultimaFigura);
                        ultimaFigura = null;
        
                        armazenador.add(figura);                
                        figurasVisiveis.add(figura);                
                        repaint();
                    }
                }
            }
            else if(tipo == TiposPrimitivos.CIRCULO){
                xMouse = e.getX();
                yMouse = e.getY();
    
                if(!primeiraVez){
                    p2 = new Ponto(xMouse, yMouse);
                    primeiraVez = true;
    
                    Figura figura = ultimaFigura;
                    figurasVisiveis.remove(ultimaFigura);
                    ultimaFigura = null;
    
                    armazenador.add(figura);
                    figurasVisiveis.add(figura);
                    repaint();
                }
            }
    
            else if(tipo == TiposPrimitivos.TRIANGULO){
                xMouse = e.getX();
                yMouse = e.getY();
    
                if(terceiraVez){
                    p3 = new Ponto(xMouse, yMouse);
                    terceiraVez = false;
                    primeiraVez = true;
                    nPto++;
    
                    Figura figura = ultimaFigura;
                    figurasVisiveis.remove(ultimaFigura);
                    ultimaFigura = null;
    
                    armazenador.add(figura);
                    figurasVisiveis.add(figura);
                    repaint();
                }
            }
    
            else if(tipo == TiposPrimitivos.RETANGULO){
                xMouse = e.getX();
                yMouse = e.getY();
    
                if(!primeiraVez){                
                    p2 = new Ponto(xMouse, yMouse);
                    primeiraVez = true;
    
                    Figura figura = ultimaFigura;
                    figurasVisiveis.remove(ultimaFigura);
                    ultimaFigura = null;
    
                    armazenador.add(figura);
                    figurasVisiveis.add(figura);
                    repaint();
                }
            }
        }
    }           

    public void mouseClicked(MouseEvent e) {
        this.msg.setText("CLICOU: " + e.getButton());
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }

    public void mouseDragged(MouseEvent e) {
        arrastado = true;
        if(tipo == TiposPrimitivos.RETA){
            xMouse = e.getX();
            yMouse = e.getY();
            if(!primeiraVez){                
                p2 = new Ponto(xMouse, yMouse);                

                Figura figura = new Figura(
                        2,
                        TiposPrimitivos.RETA,
                        p1,
                        p2,
                        espessura,
                        cor
                );
                
                if(ultimaFigura != null) figurasVisiveis.remove((figurasVisiveis.size() - 1));
                figurasVisiveis.add(figura);
                ultimaFigura = figura;
                repaint();
            }
        }
        else if(tipo == TiposPrimitivos.CIRCULO){
            xMouse = e.getX();
            yMouse = e.getY();
            if(!primeiraVez){                
                p2 = new Ponto(xMouse, yMouse);                

                Figura figura = new Figura(
                        2,
                        TiposPrimitivos.CIRCULO,
                        p1,
                        p2,
                        espessura,
                        cor
                );

                if(ultimaFigura != null) figurasVisiveis.remove((figurasVisiveis.size() - 1));
                figurasVisiveis.add(figura);
                ultimaFigura = figura;
                repaint();
            }
        }

        else if(tipo == TiposPrimitivos.TRIANGULO){
            xMouse = e.getX();
            yMouse = e.getY();
            
            if(terceiraVez){
                p3 = new Ponto(xMouse, yMouse);               

                Figura figura = new Figura(
                        3,
                        TiposPrimitivos.TRIANGULO,
                        p1,
                        p2,
                        p3,
                        espessura,
                        cor
                );

                if(ultimaFigura != null) figurasVisiveis.remove((figurasVisiveis.size() - 1));
                figurasVisiveis.add(figura);
                ultimaFigura = figura;
                repaint();
            }
        }

        else if(tipo == TiposPrimitivos.RETANGULO){
            xMouse = e.getX();
            yMouse = e.getY();

            if(!primeiraVez){
                
                p2 = new Ponto(xMouse, yMouse);                

                Figura figura = new Figura(
                        2,
                        TiposPrimitivos.RETANGULO,
                        p1,
                        p2,
                        espessura,
                        cor
                );

                if(ultimaFigura != null) figurasVisiveis.remove((figurasVisiveis.size() - 1));
                figurasVisiveis.add(figura);
                ultimaFigura = figura;
                repaint();
            }
        }
    }

    /**
     * mouseMoved evento de movimentação do mouse. Mostra posicao do mouse no painel
     *
     * @param e A parameter
     */
    public void mouseMoved(MouseEvent e) {
        this.msg.setText("("+e.getX() + ", " + e.getY() + ")");
        //System.out.println("("+e.getX() + ", " + e.getY() + ")");
    }

    /**
     * Desenha uma figura no painel de desenho de acordo com seu tipo primitivo.
     * A figura pode ser um ponto, reta, círculo, triângulo ou retângulo, e será
     * desenhada utilizando métodos especializados para cada tipo.
     *
     * @param figura Figura a ser desenhada, contendo informações como tipo, pontos, espessura e cor.
     */
    public void desenharFigura(Graphics g, Figura figura){

        if(figura.getTipo() == TiposPrimitivos.PONTO){
            FiguraPontos.desenharPonto(
                    g,
                    (int) figura.getP1().getX(),
                    (int) figura.getP1().getY(),
                    "p" + nPto,
                    figura.getEspessura(),
                    figura.getCor()
            );
        }
        else if(figura.getTipo() == TiposPrimitivos.RETA){
            FiguraRetas.desenharReta(
                    g,
                    figura.getP1(),
                    figura.getP2(),
                    "p" + nPto,
                    figura.getEspessura(),
                    figura.getCor()
            );
        }
        else if(figura.getTipo() == TiposPrimitivos.CIRCULO){
            FiguraCirculos.desenharCirculo(
                    g,
                    figura.getP1(),
                    figura.getP2(),
                    "",
                    figura.getEspessura(),
                    figura.getCor()
            );
        }
        else if(figura.getTipo() == TiposPrimitivos.TRIANGULO){
            FiguraTriangulos.desenharTriangulo(
                    g,
                    figura.getP1(),
                    figura.getP2(),
                    figura.getP3(),
                    "p" + nPto,
                    figura.getEspessura(),
                    figura.getCor()
            );
        }
        else if(figura.getTipo() == TiposPrimitivos.RETANGULO){
            FiguraRetangulos.desenharRetangulo(
                    g,
                    figura.getP1(),
                    figura.getP2(),
                    "p" + nPto,
                    figura.getEspessura(),
                    figura.getCor()
            );
        }
    }
    
    /**
     * Limpa a tela sem esvaziar a ED.
     */
    public void limparTela(){
        figurasVisiveis.clear();
        repaint();
    }

    /**
     *
     * @param figuras
     */
    public void redesenhar(ArrayList<Figura> figuras){
        figurasVisiveis.clear();
        figurasVisiveis.addAll(figuras);
        repaint();
    }
}