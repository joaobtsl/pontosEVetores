package testes;

import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;
import ponto.Ponto;
import save.SaveJson;

import java.awt.Color;
import java.io.IOException;

/**
 * Teste da persistência JSON utilizando figuras criadas diretamente no código.
 */
public class TestaJson {

    /**
     * Cria um desenho de teste e grava sua representação no arquivo desenho.json.
     *
     * @param args argumentos da linha de comando
     * @throws IOException se ocorrer uma falha ao gravar o arquivo de teste
     */
    public static void main(String[] args) throws IOException {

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

        SaveJson.salvarDesenho(
                armazenador,
                700,
                600,
                "desenho.json"
        );
    }
}
