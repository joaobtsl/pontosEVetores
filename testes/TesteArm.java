package testes;

import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;

import java.awt.Color;
import ponto.Ponto;


/**
 * Classe principal para execução de testes com as classes Ponto, Figura, TiposPrimitivos, e Armazenador.
 * Representa um exemplo funcional de manipulação de figuras geométricas armazenadas em uma estrutura de dados.
 *
 * O programa cria pontos e figuras variados, armazena-os em um objeto do tipo Armazenador,
 * e posteriormente realiza operações como remoção e impressão do estado atual das figuras armazenadas.
 */
public class TesteArm {
    public static void main(String args[]) {

        Ponto p1 = new Ponto();
        Ponto p2 = new Ponto(1, 1);
        Ponto p3 = new Ponto(2.0, 2.0);
        Ponto p4 = new Ponto(p3);

        Figura f1 = new Figura(
                3,
                TiposPrimitivos.TRIANGULO,
                p2,
                p1,
                p3,
                5,
                Color.BLACK
        );

        Figura f2 = new Figura(
                1,
                TiposPrimitivos.PONTO,
                p4,
                5,
                Color.BLACK
        );

        Armazenador arm = new Armazenador();

        arm.add(f1);
        arm.add(f2);

        System.out.println(arm);

        System.out.println("Removendo f1");
        arm.remover(0);

        System.out.println(arm);
    }
}
