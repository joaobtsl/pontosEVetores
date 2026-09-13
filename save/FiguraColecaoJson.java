package save;

import java.util.ArrayList;

/**
 * Representa uma coleção de figuras no arquivo JSON persistido pelo aplicativo.
 */
public class FiguraColecaoJson {

    ArrayList<PontoFiguraJson> ponto = new ArrayList<>();
    ArrayList<RetaJson> reta = new ArrayList<>();
    ArrayList<TrianguloJson> triangulo = new ArrayList<>();
    ArrayList<RetanguloJson> retangulo = new ArrayList<>();
    ArrayList<CirculoJson> circulo = new ArrayList<>();
}