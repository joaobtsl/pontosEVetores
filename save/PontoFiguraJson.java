package save;

/**
 * Representa um ponto de uma figura geométrica no formato JSON.
 * Esta classe é utilizada para serialização e deserialização de dados geométricos.
 */
public class PontoFiguraJson {

    double x;
    double y;
    CorJson cor;
    int esp;
    String id;

    public PontoFiguraJson(double x,
                           double y,
                           CorJson cor,
                           int esp,
                           String id) {

        this.x = x;
        this.y = y;
        this.cor = cor;
        this.esp = esp;
        this.id = id;
    }
}