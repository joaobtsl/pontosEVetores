package save;

/**
 * Representa um triângulo no formato JSON.
 * Esta classe é utilizada para serialização e deserialização de triângulos.
 */
public class TrianguloJson {

    PontoJson p1;
    PontoJson p2;
    PontoJson p3;
    CorJson cor;
    int esp;
    String id;

    public TrianguloJson(PontoJson p1,
                         PontoJson p2,
                         PontoJson p3,
                         CorJson cor,
                         int esp,
                         String id) {

        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.cor = cor;
        this.esp = esp;
        this.id = id;
    }
}
