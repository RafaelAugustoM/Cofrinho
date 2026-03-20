package cofrinho;

//Classe abstrata que serve de modelo para todas as moedas
public abstract class Moeda {
 protected double valor; // guarda o valor da moeda

 public Moeda(double valor) {
     this.valor = valor;
 }

 // cada moeda vai mostrar suas informações
 public abstract void info();

 // cada moeda vai converter seu valor para reais
 public abstract double converter();
}