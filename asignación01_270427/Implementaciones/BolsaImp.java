/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asignación01_270427.Implementaciones;

import asignación01_270427.BolsaAbstracta;
import java.util.Random;

/**
 *
 * @author meris
 */
public class BolsaImp extends BolsaAbstracta {

    public BolsaImp(int tamBolsa) {
        super(tamBolsa);
    }

    


    @Override
    public String toString() {
                StringBuilder stringB = new StringBuilder("[");
        for(int i = 0; i < numObjetos; i++) {
            stringB.append("objetoX" + objetos[i]);
            if (i <numObjetos - 1) {
                stringB.append(", ");
            }
        }
        stringB.append("]");
        return stringB.toString();
    }

    @Override
    public int obtenNumObjetos() {
        return this.numObjetos;
    }

    @Override
    public boolean vacia() {
        return this.numObjetos == 0;
    }

    @Override
    public void agrega(Integer objeto) throws Exception {
        if (numObjetos >= tamBolsa) {
            throw new ExceptionBolsa("No caben mas objetos en la perra bolsita :C");
        }
            objetos[numObjetos] = objeto;
            numObjetos++;
    }
    
@Override
    public Integer remueveParametro(Integer objeto) throws Exception {
        if (vacia()) {
            throw new ExceptionBolsa("no hay objetos");
        }
        for(int i = 0; i < numObjetos; i++) {
            if(objetos[i].equals(objeto)) {
                Integer Eliminado = objetos[i];
                for (int x = i; x < numObjetos - 1; x++) {
                    objetos[x] = objetos[x + 1];
                }
                
                objetos[numObjetos - 1] = null;
                numObjetos--;
                return Eliminado;
            }
        }
        return null;
    }

    @Override
    public Integer remueveRandom() throws Exception {
        if (vacia()) {
            throw new ExceptionBolsa("Sin objetos");
            }
            int index = new Random().nextInt(numObjetos);
            Integer eliminado = objetos[index];
            
             for(int i = index; i < numObjetos -1; i++) {
              objetos[i] = objetos[i+1];
          }
          
          objetos[numObjetos -1] = null;
          numObjetos--;
          return eliminado;
    }
    
    @Override
    public void limpia() {
        for (int i = 0; i < numObjetos; i++) {
            objetos[i] = null;
        }
    }

    @Override
    public int cuenta(Integer objeto) {
        int contador = 0;
        for(int i = 0; i < numObjetos; i++){
            if (objetos[i].equals(objeto)) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public boolean contiene(Integer objeto) {
         for(int i = 0; i < numObjetos; i++) {
            if(objetos[i].equals(objeto)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Integer[] obtenObjetos() {
          return objetos;
    }
}
    

