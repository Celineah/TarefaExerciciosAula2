import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

import javax.management.RuntimeErrorException;

public class Teste {

   
    public static Optional<Produto> buscaNome(List<Produto> produtos, String nome) {
        return produtos.stream()
                .filter(produto -> produto.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    public static void main(String[] args) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("celular",1200.00, "Eletrônicos"));
        produtos.add(new Produto("tablet",3000.00, "Eletrônicos"));
        produtos.add(new Produto("fones",800.00, "Eletrônicos"));
        produtos.add(new Produto("Dicionario",501.00, "Livros"));
        produtos.add(new Produto("Revista",25.00, "Livros"));
        produtos.add(new Produto("Camiseta",50.00, "Roupas"));
        produtos.add(new Produto("Calça",301.00, "Roupas"));
        produtos.add(new Produto("Camisa sociai",70.00, "Roupas"));

        for (Produto produto : produtos) {
            if ((produto.getCategoria().equals("Eletrônicos"))) {
                System.out.println(produto.getNome() + " R$" + produto.getPreco());
            }
       }
        System.out.println("\n");

            produtos.stream()
            .filter(produto -> produto.getCategoria().equals("Eletrônicos"))
            .forEach(produto -> System.out.println(produto.getNome() + " R$" + produto.getPreco()));

        System.out.println("\n");
         System.out.println("Atividade B");

     List<Double> precos = produtos.stream()
     .filter(produto -> produto.getPreco() > 500.0)
     .map(Produto::getPreco)
     .collect(Collectors.toList());

     System.out.println(precos);

     System.out.println("\n");
    System.out.println("Atividade C");

    Double total = produtos.stream()
     .filter(produto -> produto.getCategoria().equals("Livros"))
     .mapToDouble(Produto::getPreco)
     .sum();

       System.out.println("Total da soma do valor dos Livros: R$" + total);

    System.out.println("\n");
    System.out.println("Atividade D e E");

       Scanner leitor = new Scanner(System.in);
       System.out.println("Digite o nome do produto: ");
       String leitura = leitor.nextLine();
       
       
        buscaNome(produtos, leitura)
          .ifPresent(produto -> System.out.println("Detalhes do produto: " + produto.getNome() + " R$" + produto.getPreco()));


       

        leitor.close();

            System.out.println("\n");
    System.out.println("Atividade F");



    }
}

