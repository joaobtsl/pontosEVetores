package model;

import ponto.Ponto;
import java.awt.Color;
/**
 * Classe para armazernar informações de uma figura.
 * 
 * @author Pedro Cione
 * @version 18/08
 */
public class Figura
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private int qtdPontos = 0;
    private TiposPrimitivos tipo;
    private Ponto[] pontos = new Ponto[4];

    private int espessura;
    private Color cor;
    
    /**
     * Construtor para objetos da classe Figura com um ponto
     */
    public Figura(
        int qtdPontos,
        TiposPrimitivos tipo,
        Ponto P1,
        int espessura,
        Color cor)
    {
        this.qtdPontos = qtdPontos;
        this.tipo = tipo;
        this.espessura = espessura;
        this.cor = cor;

        this.pontos[1] = P1;
    }
    
    /**
     * Construtor para objetos da classe Figura com dois pontos
     */
    public Figura(int qtdPontos, TiposPrimitivos tipo, Ponto P1, Ponto P2, int espessura, Color cor)
    {
        // inicializa variáveis de instância
        this.qtdPontos = qtdPontos;
        this.tipo = tipo;
        this.espessura = espessura;
        this.cor = cor;
        
        //guardar pontos
        this.pontos[1] = P1;
        this.pontos[2] = P2;
        
    }
    
    /**
     * Construtor para objetos da classe Figura com três pontos
     */
    public Figura(
            int qtdPontos,
            TiposPrimitivos tipo,
            Ponto P1,
            Ponto P2,
            Ponto P3,
            int espessura,
            Color cor)
    {
        // inicializa variáveis de instância
        this.qtdPontos = qtdPontos;
        this.tipo = tipo;
        this.espessura = espessura;
        this.cor = cor;
        
        //guardar pontos
        this.pontos[1] = P1;
        this.pontos[2] = P2;
        this.pontos[3] = P3;
    }
    
    public String toString() {
        if(qtdPontos == 1){
                    return "Quantidade de pontos: " + qtdPontos + "\n" + "P1: " + pontos[1];
        }else if(qtdPontos == 2){
                    return "Quantidade de pontos: " + qtdPontos + "\n" + "P1: " + pontos[1]+ "\n" +  "P2: " + pontos[2];
        }else{
                    return "Quantidade de pontos: " + qtdPontos + "\n" + "P1: " + pontos[1] + "\n" +  "P2: " + pontos[2] + "\n" +  "P3: " + pontos[3];
        }
    }
    
    /**
     * @return o tipo do primitivo armazenado nesta figura
     */
    public TiposPrimitivos getTipo() {
        return tipo;
    }

    /**
     * @return quantos pontos essa figura realmente usa (1, 2 ou 3)
     */
    public int getQtdPontos() {
        return qtdPontos;
    }

    /**
     * @return o primeiro ponto da figura (sempre existe)
     */
    public Ponto getP1() {
        return pontos[1];
    }

    /**
     * @return o segundo ponto da figura (null se a figura só tiver 1 ponto)
     */
    public Ponto getP2() {
        return pontos[2];
    }

    /**
     * @return o terceiro ponto da figura (null se a figura tiver menos de 3 pontos)
     */
    public Ponto getP3() {
        return pontos[3];
    }

    /**
     * Obtém o valor da espessura da figura
     *
     * @return a espessura da figura
     */
    public int getEspessura() {
        return espessura;
}

    /**
     * Obtém a cor da figura
     *
     * @return a cor da figura
     */
    public Color getCor() {
        return cor;
}
}