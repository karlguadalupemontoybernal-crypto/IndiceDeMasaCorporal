
package indicedemasacorporal;

public class IndiceDeMasaCorporal {
  // Calcular IMC
    public double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    // Interpretación del IMC
    public String interpretarIMC(double imc) {

        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25) {
            return "Peso normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
    }

 
    
}
