package cofrinho;

//Classe Cofrinho que guarda todas as moedas
import java.util.ArrayList;

public class Cofrinho {
 private ArrayList<Moeda> listaMoedas = new ArrayList<>(); // lista de moedas

 // adiciona moeda na lista
 public void adicionar(Moeda m) {
     listaMoedas.add(m);
 }

 // remove moeda pelo tipo e valor
 public boolean removerPorValor(Moeda moeda) {
     for (Moeda m : listaMoedas) {
         // compara tipo da classe e valor
         if (m.getClass() == moeda.getClass() && m.valor == moeda.valor) {
             listaMoedas.remove(m);
             return true; // removida com sucesso
         }
     }
     return false; // não encontrada
 }

 // mostra todas as moedas que estão guardadas
 public void listagemMoedas() {
     for (Moeda m : listaMoedas) {
         m.info(); // chama o método info da moeda
     }
 }

 // soma todas as moedas convertidas em reais
 public double totalConvertido() {
     double total = 0;
     for (Moeda m : listaMoedas) {
         total += m.converter(); // usa polimorfismo para converter cada tipo
     }
     return total;
 }
}