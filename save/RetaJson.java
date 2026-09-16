package save;

/**
 * Representa uma reta no formato JSON.
 * Esta classe é utilizada para serialização e deserialização de retas.
 */
public class RetaJson {

    PontoJson p1;
    PontoJson p2;
    CorJson cor;
    int esp;
    String id;

    public RetaJson(PontoJson p1,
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
