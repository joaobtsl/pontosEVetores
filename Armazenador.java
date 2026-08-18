
import java.util.ArrayList;

/**
 * Armazenador de figuras.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Armazenador
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    ArrayList<Figura> arm = new ArrayList<Figura>();

    /**
     * Construtor para objetos da classe Armazenador
     */
    public Armazenador()
    {
        // inicializa variáveis de instância
        
    }
    
    public void add(Figura f){
        arm.add(f);
    }
    
    public void mostrar(){
        System.out.println(arm);
    }
}