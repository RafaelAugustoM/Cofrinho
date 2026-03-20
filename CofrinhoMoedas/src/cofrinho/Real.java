package cofrinho;

//Classe Real
public class Real extends Moeda {
 public Real(double valor) {
     super(valor); // chama o construtor da classe mãe
 }

 @Override
 public void info() {
     System.out.println("Real: " + valor);
 }

 @Override
 public double converter() {
     return valor; // já em reais
 }
}