
/**
 * Circulo matematica.
 *
 * @author Julio
 * @version 12/08/2020
 */
public class Circulo {
 
    // Atributos da Circulo
    private Ponto pc;
    private double raio;

    /**
     * Constructor for objects of class Circulo
     */
    public Circulo(int xc, int yc, double raio) {
        setPc(new Ponto(xc, yc));       
        setRaio(raio);
    }    
    
    public Circulo(Ponto pc, double raio) {
        setPc(pc);   
        setRaio(raio);
    }
    
    public Circulo (Circulo r){
        setPc(r.getPc());
        setRaio(r.getRaio());
    }
    
    public void setPc(Ponto p){
        this.pc = p;
    }
    
    public Ponto getPc(){
        return this.pc;
    }
    
    public void setRaio(double r){
        this.raio = r;
    }
    
    public double getRaio(){
        return this.raio;
    }    
    
    /**
     * Method toString
     *
     * @return The return value
     */
    public String toString(){
        String s = "Pc: " + getPc().toString();
        //s = s + "\nEq. da Circulo: y = " + calcularM() + "*x + " + calcularB();
        return s;
    }
   
}
