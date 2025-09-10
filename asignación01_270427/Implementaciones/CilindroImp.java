
package asignación01_270427.Implementaciones;

import asignación01_270427.CilindroAbstracto;


public class CilindroImp extends CilindroAbstracto {
   
    public CilindroImp(double radio, double altura) {
            if (radio < 0 || altura < 0) {
                throw new IllegalArgumentException ("el radio y la altura no pueden ser negativos.");
            }
                super(radio, altura);
    }
    
    @Override
    public double getAltura() {
        return altura;
    }

    @Override
    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    @Override
    public double getRadio() {
        return radio;
    }

    @Override
    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    @Override
    public double CalcularArea() {
        return 2 * Math.PI * Math.pow(radio, 2) + 2 * Math.PI * radio * altura;
    }
    
    @Override
    public double CalcularVolumen() {
        return Math.PI * Math.pow(radio, 2) * altura;
        
    }
    @Override
    public String toString() {
        return "Radio del cilindro: " + getRadio() + " Altura del cilindro: " + getAltura();
    }
    
}
