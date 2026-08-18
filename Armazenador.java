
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
    
    @Override
    public String toString(){
        String a = new String();
        for(int i = 0; i < arm.size(); i++){
            a += arm.get(i) + "\n";
        }
        return a;
    }
}