package save;

/**
 * Representa a raiz do arquivo JSON persistido pelo aplicativo.
 */
public class ArquivoJson {

    FiguraColecaoJson figura;

    /**
     * Cria a estrutura raiz do arquivo JSON.
     *
     * @param figura coleções de figuras que serão persistidas
     */
    public ArquivoJson(FiguraColecaoJson figura) {
        this.figura = figura;
    }
}
