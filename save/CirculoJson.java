package save;

public class CirculoJson {

    PontoJson centro;
    PontoJson raio;
    CorJson cor;
    int esp;
    String id;

    public CirculoJson(PontoJson centro,
                       PontoJson raio,
                       CorJson cor,
                       int esp,
                       String id) {

        this.centro = centro;
        this.raio = raio;
        this.cor = cor;
        this.esp = esp;
        this.id = id;
    }
}
