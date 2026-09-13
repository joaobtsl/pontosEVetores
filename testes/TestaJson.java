package testes;

import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;
import ponto.Ponto;
import save.SaveJson;

import java.awt.Color;

public class TestaJson {

    public static void main(String[] args) {

        Armazenador armazenador = new Armazenador();

        armazenador.add(
                new Figura(
                        2,
                        TiposPrimitivos.RETA,
                        new Ponto(100, 100),
                        new Ponto(300, 300),
                        5,
                        Color.RED
                )
        );

        armazenador.add(
                new Figura(
                        3,
                        TiposPrimitivos.TRIANGULO,
                        new Ponto(100, 100),
                        new Ponto(300, 100),
                        new Ponto(200, 300),
                        7,
                        Color.BLUE
                )
        );

        System.out.println(
                SaveJson.desenhoParaJson(
                        armazenador,
                        700,
                        600
                )
        );
    }
}
