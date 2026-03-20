package cofrinho;

//Classe Principal 
import java.util.Scanner;

public class Principal {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Cofrinho cofrinho = new Cofrinho(); // cria o cofrinho

     int opcao;
     do {
         // menu 
         System.out.println("1 - Adicionar moeda");
         System.out.println("2 - Remover moeda");
         System.out.println("3 - Listar moedas");
         System.out.println("4 - Total em reais");
         System.out.println("0 - Sair");
         System.out.print("Digite opção: ");
         opcao = sc.nextInt();

         switch (opcao) {
             case 1:
                 // escolher tipo de moeda
                 System.out.println("1 - Real");
                 System.out.println("2 - Dólar");
                 System.out.println("3 - Euro");
                 int tipoAdd = sc.nextInt();

                 System.out.print("Valor: ");
                 double valorAdd = sc.nextDouble();

                 Moeda moedaAdd = null;
                 if (tipoAdd == 1) moedaAdd = new Real(valorAdd);
                 if (tipoAdd == 2) moedaAdd = new Dolar(valorAdd);
                 if (tipoAdd == 3) moedaAdd = new Euro(valorAdd);

                 if (moedaAdd != null) {
                     cofrinho.adicionar(moedaAdd); // adiciona no cofrinho
                     System.out.println("Moeda adicionada.");
                 }
                 break;

             case 2:
                 // escolher tipo de moeda para remover
                 System.out.println("1 - Real");
                 System.out.println("2 - Dólar");
                 System.out.println("3 - Euro");
                 int tipoRemover = sc.nextInt();

                 System.out.print("Valor da moeda: ");
                 double valorRemover = sc.nextDouble();

                 Moeda moedaRemover = null;
                 if (tipoRemover == 1) moedaRemover = new Real(valorRemover);
                 if (tipoRemover == 2) moedaRemover = new Dolar(valorRemover);
                 if (tipoRemover == 3) moedaRemover = new Euro(valorRemover);

                 if (moedaRemover != null) {
                     boolean removida = cofrinho.removerPorValor(moedaRemover);
                     if (removida) {
                         System.out.println("Moeda removida.");
                     } else {
                         System.out.println("Moeda não encontrada.");
                     }
                 }
                 break;

             case 3:
                 cofrinho.listagemMoedas(); // mostra moedas
                 break;

             case 4:
                 System.out.println("Total em reais: " + cofrinho.totalConvertido());
                 break;
         }
     } while (opcao != 0);

     sc.close(); 
 }
}