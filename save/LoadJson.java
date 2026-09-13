package save;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;
import ponto.Ponto;

import java.awt.Color;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Responsável pela leitura de arquivos JSON de desenho e pela reconstrução
 * das figuras do aplicativo a partir das informações persistidas.
 */
public class LoadJson {

    private static final Gson gson = new GsonBuilder().create();

    /**
     * Lê um arquivo JSON e reconstrói todas as figuras em um novo armazenador.
     * As coordenadas normalizadas do arquivo são convertidas novamente para
     * pixels conforme as dimensões atuais da área de desenho.
     *
     * @param caminho caminho do arquivo JSON que será importado
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @return novo armazenador contendo todas as figuras importadas
     * @throws IOException se o arquivo não puder ser lido ou possuir JSON inválido
     * @throws IllegalArgumentException se as dimensões da área de desenho forem inválidas
     */
    public static Armazenador carregarDesenho(Path caminho,
                                              int largura,
                                              int altura) throws IOException {

        if (largura <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Dimensões da área de desenho inválidas.");
        }

        ArquivoJson arquivoJson;

        try (Reader arquivo = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            arquivoJson = gson.fromJson(arquivo, ArquivoJson.class);
        }
        catch (JsonParseException e) {
            throw new IOException("O arquivo selecionado não contém um JSON válido.", e);
        }

        if (arquivoJson == null || arquivoJson.figura == null) {
            throw new IOException("O arquivo não contém uma estrutura de desenho válida.");
        }

        FiguraColecaoJson figuras = arquivoJson.figura;
        Armazenador armazenador = new Armazenador();

        if (figuras.ponto != null) {
            for (PontoFiguraJson ponto : figuras.ponto) {
                armazenador.add(
                        new Figura(
                                1,
                                TiposPrimitivos.PONTO,
                                converterPonto(ponto.x, ponto.y, largura, altura),
                                ponto.esp,
                                converterCor(ponto.cor)
                        )
                );
            }
        }

        if (figuras.reta != null) {
            for (RetaJson reta : figuras.reta) {
                armazenador.add(
                        new Figura(
                                2,
                                TiposPrimitivos.RETA,
                                converterPonto(reta.p1, largura, altura),
                                converterPonto(reta.p2, largura, altura),
                                reta.esp,
                                converterCor(reta.cor)
                        )
                );
            }
        }

        if (figuras.triangulo != null) {
            for (TrianguloJson triangulo : figuras.triangulo) {
                armazenador.add(
                        new Figura(
                                3,
                                TiposPrimitivos.TRIANGULO,
                                converterPonto(triangulo.p1, largura, altura),
                                converterPonto(triangulo.p2, largura, altura),
                                converterPonto(triangulo.p3, largura, altura),
                                triangulo.esp,
                                converterCor(triangulo.cor)
                        )
                );
            }
        }

        if (figuras.retangulo != null) {
            for (RetanguloJson retangulo : figuras.retangulo) {
                armazenador.add(
                        new Figura(
                                2,
                                TiposPrimitivos.RETANGULO,
                                converterPonto(retangulo.p1, largura, altura),
                                converterPonto(retangulo.p2, largura, altura),
                                retangulo.esp,
                                converterCor(retangulo.cor)
                        )
                );
            }
        }

        if (figuras.circulo != null) {
            for (CirculoJson circulo : figuras.circulo) {
                armazenador.add(
                        new Figura(
                                2,
                                TiposPrimitivos.CIRCULO,
                                converterPonto(circulo.centro, largura, altura),
                                converterPonto(circulo.raio, largura, altura),
                                circulo.esp,
                                converterCor(circulo.cor)
                        )
                );
            }
        }

        return armazenador;
    }

    /**
     * Converte um ponto normalizado do JSON para coordenadas em pixels.
     *
     * @param ponto ponto normalizado armazenado no JSON
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @return ponto reconstruído em coordenadas de tela
     */
    private static Ponto converterPonto(PontoJson ponto,
                                        int largura,
                                        int altura) {

        return converterPonto(ponto.x, ponto.y, largura, altura);
    }

    /**
     * Converte um par de coordenadas normalizadas para um ponto em pixels.
     *
     * @param x coordenada horizontal normalizada
     * @param y coordenada vertical normalizada
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @return ponto reconstruído em coordenadas de tela
     */
    private static Ponto converterPonto(double x,
                                        double y,
                                        int largura,
                                        int altura) {

        return new Ponto(
                x * largura,
                y * altura
        );
    }

    /**
     * Converte a representação RGB armazenada no JSON para uma cor do AWT.
     *
     * @param cor representação RGB persistida no arquivo
     * @return cor reconstruída para uso no desenho
     */
    private static Color converterCor(CorJson cor) {
        return new Color(
                cor.r,
                cor.g,
                cor.b
        );
    }
}
