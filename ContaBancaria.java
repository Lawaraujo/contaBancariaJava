import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) {
      Scanner leitura = new Scanner(System.in);
      String nome = "Laudelino Araújo";
      String tipoConta = "Corrente";
      double saldo = 1599.99;
      int opcao = 0;
      String menu = """
                ** Digite sua opção **
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor 
                4 - Sair

                """;

        System.out.println("\n***************************************");
        System.out.println("\nNome do Cliente: " + nome);
        System.out.println("Saldo atual: " + saldo);
        System.out.println("\n ***************************************");

        while (opcao != 4){
            System.out.println(menu);
            opcao = leitura.nextInt();


            if (opcao == 1) {
                System.out.println("O saldo atualizado é " + saldo + "\n");

            }else if (opcao == 2){
                System.out.println("Digite o valor a ser transferido \n");
                double valor = leitura.nextDouble();
                if (valor > saldo){
                    System.out.println("Saldo insuficiente \n");
                }else{
                    saldo -= valor;
                }
            }else if (opcao == 3) {
                System.out.println("Digite o valor a ser recebido \n");
                double valorRecebido = leitura.nextDouble();
                saldo += valorRecebido;
            }else if (opcao !=4){
                System.out.println("Opção invalida, escolha uma opção \n");
                System.out.println(menu);
                opcao = leitura.nextInt();
            }
          
      }
    }
}

