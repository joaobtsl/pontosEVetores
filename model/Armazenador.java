package model;

import java.util.ArrayList;

/**
 * Armazenador de figuras.
 * 
 * @author Pedro Cione
 * @version 24/08/2026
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
    
    /**
     * Retorna lista de figuras de acordo com o tipo.
     * 
     * @param tipo primitivo desejado (PONTO, RETA, CIRCULO, TRIANGULO, RETANGULO)
     * @return lista somente com as figuras daquele tipo
     */
    public ArrayList<Figura> getPorTipo(TiposPrimitivos tipo){
        ArrayList<Figura> resultado = new ArrayList<Figura>();
        for(Figura f : arm){
            if(f.getTipo() == tipo){
                resultado.add(f);
            }
            else if(tipo == TiposPrimitivos.TODOS){
                resultado.add(f);
            }
        }
        return resultado;
    }
    
    /**
     * Esvazia a ED. 
     * Diferente de limpar a tela.
     */
    public void limparED(){
        arm.clear();
    }
    
    /**
     * Remove a figura de uma posição específica da ED.
     *
     * @param indice posição a remover
     */
    public void remover(int indice){
        arm.remove(indice);
    }
}