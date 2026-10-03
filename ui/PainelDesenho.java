package ui;

import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;
import TransformaçãoGeometrica.TransfGeometricaComposta;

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

    // Modo espelhamento: estados e pontos do eixo (reta invisivel)
    private static final int ESPELHO_INATIVO = 0;
    private static final int ESPELHO_AGUARDA_P1 = 1;
    private static final int ESPELHO_AGUARDA_P2 = 2;
    private static final int ESPELHO_ATIVO = 3;
    private int estadoEspelho = ESPELHO_INATIVO;
    private Ponto eixoP1;
    private Ponto eixoP2;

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
                FiguraPontos.desenharPonto(g, xMouse, yMouse, "", espessura, cor);
            }
            else if(tipo == TiposPrimitivos.RETA){
                p2 = new Ponto(xMouse, yMouse);
                FiguraRetas.desenharReta(g, p1, p2, "", espessura, cor);
            }
            else if(tipo == TiposPrimitivos.CIRCULO){
                p2 = new Ponto(xMouse, yMouse);
                FiguraCirculos.desenharCirculo(g, p1, p2, "", espessura, cor);
            }
            else if(tipo == TiposPrimitivos.TRIANGULO && terceiraVez){
                p3 = new Ponto(xMouse, yMouse);
                FiguraTriangulos.desenharTriangulo(g, p1, p2, p3, "", espessura, cor);
            }
            else if(tipo == TiposPrimitivos.RETANGULO){
                p2 = new Ponto(xMouse, yMouse);
                FiguraRetangulos.desenharRetangulo(g, p1, p2, "", espessura, cor);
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
        if(estadoEspelho == ESPELHO_AGUARDA_P1 || estadoEspelho == ESPELHO_AGUARDA_P2){
            tratarCliqueEixo(e.getX(), e.getY());
            return;
        }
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

            registrarFigura(figura);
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

                registrarFigura(figura);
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

                registrarFigura(figura);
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

                registrarFigura(figura);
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

                registrarFigura(figura);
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

                        registrarFigura(figura);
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

                    registrarFigura(figura);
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

                    registrarFigura(figura);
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

                    registrarFigura(figura);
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
        if(estadoEspelho == ESPELHO_AGUARDA_P1 || estadoEspelho == ESPELHO_AGUARDA_P2){
            return;
        }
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
        String info = "(" + e.getX() + ", " + e.getY() + ")";
        if(estadoEspelho == ESPELHO_AGUARDA_P1){
            info += " - Espelhamento: clique no ponto P1 do eixo";
        }
        else if(estadoEspelho == ESPELHO_AGUARDA_P2){
            info += " - Espelhamento: clique no ponto P2 do eixo";
        }
        else if(estadoEspelho == ESPELHO_ATIVO){
            info += " - Espelhamento ativo";
        }
        this.msg.setText(info);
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

    /**
     * Liga o modo espelhamento: os proximos dois cliques definem P1 e P2
     * da reta (invisivel) usada como eixo de espelhamento.
     */
    public void iniciarEspelhamento(){
        estadoEspelho = ESPELHO_AGUARDA_P1;
        eixoP1 = null;
        eixoP2 = null;
        msg.setText("Espelhamento: clique no ponto P1 do eixo");
    }

    /**
     * Desliga o modo espelhamento e descarta o eixo.
     */
    public void cancelarEspelhamento(){
        estadoEspelho = ESPELHO_INATIVO;
        eixoP1 = null;
        eixoP2 = null;
        msg.setText("Espelhamento desativado");
    }

    /**
     * Trata os dois cliques que definem o eixo de espelhamento.
     */
    private void tratarCliqueEixo(int x, int y){
        Ponto clique = new Ponto(x, y);

        if(estadoEspelho == ESPELHO_AGUARDA_P1){
            eixoP1 = clique;
            estadoEspelho = ESPELHO_AGUARDA_P2;
            msg.setText("Espelhamento: clique no ponto P2 do eixo");
        }
        else if(estadoEspelho == ESPELHO_AGUARDA_P2){
            if(eixoP1.calcularDistancia(clique) < 1){
                msg.setText("Espelhamento: P2 deve ser diferente de P1");
                return;
            }
            eixoP2 = clique;
            estadoEspelho = ESPELHO_ATIVO;
            msg.setText("Espelhamento ativo");
        }
    }

    /**
     * Guarda a figura na ED e na tela. Com o espelhamento ativo, guarda
     * tambem o(s) primitivo(s) espelhado(s).
     */
    private void registrarFigura(Figura figura){
        armazenador.add(figura);
        figurasVisiveis.add(figura);

        if(estadoEspelho == ESPELHO_ATIVO){
            for(Figura espelhada : espelharFigura(figura)){
                armazenador.add(espelhada);
                figurasVisiveis.add(espelhada);
            }
        }
    }

    /**
     * Espelha um ponto em relacao ao eixo (eixoP1, eixoP2).
     */
    private Ponto espelharPonto(Ponto p){
        double[] r = TransfGeometricaComposta.espelhamentoRetaQquer(p.getX(), p.getY(), eixoP1, eixoP2);
        // arredonda para o pixel mais proximo (o desenho converte para int cortando a parte decimal)
        return new Ponto(Math.round(r[0]), Math.round(r[1]));
    }

    /**
     * Cria o espelhado de uma figura. O retangulo vira quatro retas, pois
     * apos o espelhamento ele pode ficar inclinado.
     */
    private ArrayList<Figura> espelharFigura(Figura f){
        ArrayList<Figura> resultado = new ArrayList<>();
        int esp = f.getEspessura();
        Color corFig = f.getCor();

        switch(f.getTipo()){
            case PONTO:
                resultado.add(new Figura(1, TiposPrimitivos.PONTO,
                        espelharPonto(f.getP1()), esp, corFig));
                break;
            case RETA:
            case CIRCULO:
                resultado.add(new Figura(2, f.getTipo(),
                        espelharPonto(f.getP1()), espelharPonto(f.getP2()), esp, corFig));
                break;
            case TRIANGULO:
                resultado.add(new Figura(3, TiposPrimitivos.TRIANGULO,
                        espelharPonto(f.getP1()), espelharPonto(f.getP2()),
                        espelharPonto(f.getP3()), esp, corFig));
                break;
            case RETANGULO:
                double x1 = f.getP1().getX(), y1 = f.getP1().getY();
                double x2 = f.getP2().getX(), y2 = f.getP2().getY();
                if(x1 == x2 && y1 == y2) break;

                Ponto a = espelharPonto(f.getP1());
                Ponto b = espelharPonto(new Ponto(x2, y1));
                Ponto c = espelharPonto(f.getP2());
                Ponto d = espelharPonto(new Ponto(x1, y2));

                resultado.add(new Figura(2, TiposPrimitivos.RETA, a, b, esp, corFig));
                resultado.add(new Figura(2, TiposPrimitivos.RETA, b, c, esp, corFig));
                resultado.add(new Figura(2, TiposPrimitivos.RETA, c, d, esp, corFig));
                resultado.add(new Figura(2, TiposPrimitivos.RETA, d, a, esp, corFig));
                break;
            default:
                break;
        }
        return resultado;
    }
}