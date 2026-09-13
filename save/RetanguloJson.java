package save;

/**
 * Representa um retângulo no formato JSON.
 * Esta classe é utilizada para serialização e deserialização de retângulos.
 */
public class RetanguloJson {

    PontoJson p1;
    PontoJson p2;
    CorJson cor;
    int esp;
    String id;

    public RetanguloJson(PontoJson p1,
                         PontoJson p2,
                         CorJson cor,
                         int esp,
                         String id) {

        this.p1 = p1;
        this.p2 = p2;
        this.cor = cor;
        this.esp = esp;
        this.id = id;
    }
}
