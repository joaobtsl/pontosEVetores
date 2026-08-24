
import ponto.Ponto;

/**
 * Write a description of class testes.TestaPonto here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TesteArm{
    public static void main(String args[]) {
        
        Ponto p1 = new Ponto();
        Ponto p2 = new Ponto(1, 1);
        Ponto p3 = new Ponto(2.0, 2.0);
        Ponto p4 = new Ponto(p3);
        
        
        Figura f1 = new Figura(3, TiposPrimitivos.PONTO, p2,p1,p3);
        Figura f2 = new Figura(1, TiposPrimitivos.PONTO, p4);
        Armazenador arm = new Armazenador();
        arm.add(f1);
        arm.add(f2);
        System.out.println(arm);
        
        System.out.println("Removendo f1");
        arm.remover(1);
        System.out.println(arm);

    }
}
