
package asignación01_270427;


public abstract class CilindroAbstracto {
    public double radio;
    public double altura;

    public CilindroAbstracto (double radio, double altura) {
        this.radio = radio;
        this.altura = altura;
    }
    
    public abstract double CalcularArea();
    public abstract double CalcularVolumen();
    
    
    @Override
    public abstract String toString();
    
    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    }   
    
