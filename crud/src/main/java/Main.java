import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       ProdutoService service = new ProdutoService();
        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.println("\n=== MENU ===");
            System.out.println("1 - CRIAR PRODUTO");
            System.out.println("2 - BUSCAR PRODUTO PELO ID");

            System.out.println("Escolha uma das opções: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();

                    Produto produto = service.criar(nome, preco);
                    System.out.println("Criado produto: ID " + produto.getId());
                }
                case 2 -> {
                    System.out.println("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Produto produto = service.buscarPorId(id);
                    System.out.println("Produto: " + produto.getNome() + " R$" + produto.getPreco());

                }

                default -> System.out.println("Opção inválida");
            }
        }
    }


}
