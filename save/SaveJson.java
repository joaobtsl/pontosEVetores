package save;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;
import ponto.Ponto;

import java.awt.Color;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Responsável pela conversão das figuras do aplicativo para o formato JSON
 * utilizado na persistência do desenho e pela gravação desse conteúdo em arquivo.
 */
public class SaveJson {

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    /**
     * Converte uma única figura para sua representação JSON correspondente,
     * normalizando as coordenadas em relação às dimensões da área de desenho.
     *
     * @param figura figura que será convertida
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @return representação JSON da figura
     * @throws IllegalArgumentException se o tipo da figura não for suportado
     */
    public static String figuraParaJson(Figura figura,
                                        int largura,
                                        int altura) {

        CorJson cor = converterCor(figura.getCor());

        Object figuraJson;

        switch (figura.getTipo()) {

            case PONTO -> {
                PontoJson p = converterPonto(
                        figura.getP1(),
                        largura,
                        altura
                );

                figuraJson = new PontoFiguraJson(
                        p.x,
                        p.y,
                        cor,
                        figura.getEspessura(),
                        "ponto_1"
                );
            }

            case RETA -> {
                figuraJson = new RetaJson(
                        converterPonto(figura.getP1(), largura, altura),
                        converterPonto(figura.getP2(), largura, altura),
                        cor,
                        figura.getEspessura(),
                        "reta_1"
                );
            }

            case TRIANGULO -> {
                figuraJson = new TrianguloJson(
                        converterPonto(figura.getP1(), largura, altura),
                        converterPonto(figura.getP2(), largura, altura),
                        converterPonto(figura.getP3(), largura, altura),
                        cor,
                        figura.getEspessura(),
                        "triangulo_1"
                );
            }

            case RETANGULO -> {
                figuraJson = new RetanguloJson(
                        converterPonto(figura.getP1(), largura, altura),
                        converterPonto(figura.getP2(), largura, altura),
                        cor,
                        figura.getEspessura(),
                        "retangulo_1"
                );
            }

            case CIRCULO -> {
                figuraJson = new CirculoJson(
                        converterPonto(figura.getP1(), largura, altura),
                        converterPonto(figura.getP2(), largura, altura),
                        cor,
                        figura.getEspessura(),
                        "circulo_1"
                );
            }

            default -> throw new IllegalArgumentException(
                    "Tipo de figura não suportado: " + figura.getTipo()
            );
        }

        return gson.toJson(figuraJson);
    }

    /**
     * Converte todas as figuras armazenadas para a estrutura JSON completa do desenho.
     * As figuras são separadas por tipo e recebem identificadores sequenciais próprios.
     *
     * @param armazenador estrutura que contém as figuras desenhadas
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @return representação JSON completa do desenho
     */
    public static String desenhoParaJson(Armazenador armazenador,
                                         int largura,
                                         int altura) {

        FiguraColecaoJson figuras = new FiguraColecaoJson();

        int nPonto = 1;
        int nReta = 1;
        int nTriangulo = 1;
        int nRetangulo = 1;
        int nCirculo = 1;

        for (Figura figura : armazenador.getPorTipo(TiposPrimitivos.TODOS)) {

            CorJson cor = converterCor(figura.getCor());

            switch (figura.getTipo()) {

                case PONTO -> {
                    PontoJson p = converterPonto(
                            figura.getP1(),
                            largura,
                            altura
                    );

                    figuras.ponto.add(
                            new PontoFiguraJson(
                                    p.x,
                                    p.y,
                                    cor,
                                    figura.getEspessura(),
                                    "ponto_" + nPonto
                            )
                    );

                    nPonto++;
                }

                case RETA -> {
                    figuras.reta.add(
                            new RetaJson(
                                    converterPonto(figura.getP1(), largura, altura),
                                    converterPonto(figura.getP2(), largura, altura),
                                    cor,
                                    figura.getEspessura(),
                                    "reta_" + nReta
                            )
                    );

                    nReta++;
                }

                case TRIANGULO -> {
                    figuras.triangulo.add(
                            new TrianguloJson(
                                    converterPonto(figura.getP1(), largura, altura),
                                    converterPonto(figura.getP2(), largura, altura),
                                    converterPonto(figura.getP3(), largura, altura),
                                    cor,
                                    figura.getEspessura(),
                                    "triangulo_" + nTriangulo
                            )
                    );

                    nTriangulo++;
                }

                case RETANGULO -> {
                    figuras.retangulo.add(
                            new RetanguloJson(
                                    converterPonto(figura.getP1(), largura, altura),
                                    converterPonto(figura.getP2(), largura, altura),
                                    cor,
                                    figura.getEspessura(),
                                    "retangulo_" + nRetangulo
                            )
                    );

                    nRetangulo++;
                }

                case CIRCULO -> {
                    figuras.circulo.add(
                            new CirculoJson(
                                    converterPonto(figura.getP1(), largura, altura),
                                    converterPonto(figura.getP2(), largura, altura),
                                    cor,
                                    figura.getEspessura(),
                                    "circulo_" + nCirculo
                            )
                    );

                    nCirculo++;
                }
            }
        }

        ArquivoJson arquivo = new ArquivoJson(figuras);

        return gson.toJson(arquivo);
    }

    /**
     * Salva o desenho armazenado em um arquivo JSON codificado em UTF-8.
     *
     * @param armazenador estrutura que contém as figuras desenhadas
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @param nomeArquivo nome ou caminho do arquivo JSON de destino
     * @throws IOException se ocorrer uma falha ao criar ou escrever o arquivo
     */
    public static void salvarDesenho(Armazenador armazenador,
                                     int largura,
                                     int altura,
                                     String nomeArquivo) throws IOException {

        String json = desenhoParaJson(
                armazenador,
                largura,
                altura
        );

        try (FileWriter arquivo = new FileWriter(nomeArquivo, StandardCharsets.UTF_8)) {
            arquivo.write(json);
        }
    }

    /**
     * Salva o estado atual do desenho em um novo arquivo sem sobrescrever
     * versões anteriores. Os arquivos são numerados sequencialmente como
     * desenho_001.json, desenho_002.json e assim por diante.
     *
     * @param armazenador estrutura que contém as figuras desenhadas
     * @param largura largura atual da área de desenho, em pixels
     * @param altura altura atual da área de desenho, em pixels
     * @return caminho do novo arquivo criado
     * @throws IOException se ocorrer uma falha ao criar ou escrever o arquivo
     */
    public static Path salvarNovaVersao(Armazenador armazenador,
                                        int largura,
                                        int altura) throws IOException {

        int versao = 1;
        Path caminho;

        do {
            caminho = Path.of(String.format("desenho_%03d.json", versao));
            versao++;
        }
        while (Files.exists(caminho));

        salvarDesenho(
                armazenador,
                largura,
                altura,
                caminho.toString()
        );

        return caminho;
    }

    /**
     * Converte um ponto em pixels para coordenadas normalizadas entre as dimensões
     * da área de desenho.
     *
     * @param ponto ponto original em coordenadas de tela
     * @param largura largura da área de desenho, em pixels
     * @param altura altura da área de desenho, em pixels
     * @return ponto com coordenadas normalizadas
     */
    private static PontoJson converterPonto(Ponto ponto,
                                            int largura,
                                            int altura) {

        return new PontoJson(
                ponto.getX() / largura,
                ponto.getY() / altura
        );
    }

    /**
     * Converte uma cor do AWT para a representação RGB utilizada no JSON.
     *
     * @param cor cor original da figura
     * @return representação RGB da cor para persistência
     */
    private static CorJson converterCor(Color cor) {

        return new CorJson(
                cor.getRed(),
                cor.getGreen(),
                cor.getBlue()
        );
    }
}
