import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 2500.0;
        double recebido = 0;
        double transferido = 0;
        int numero_digitado = 0;

        System.out.printf("""
                Dados iniciais do cliente:


                Nome: Jacqueline
                Tipo de conta: Corrente
                Saldo inicial: R$%.2f

                """, saldo);

        while (numero_digitado != 4) {
            System.out.println("""
                        Operações

                        1- Consultar saldos;
                        2- Receber valor;
                        3- Transferir valor;
                        4- Sair

                    Digite a opção desejada:
                    """);
            numero_digitado = sc.nextInt();

            if (numero_digitado == 1) {
                System.out.println("O saldo é R$" + saldo);
            } else if (numero_digitado == 2) {
                System.out.println("Digite um valor a receber: R$");
                recebido = sc.nextInt();
                saldo += recebido;
                System.out.println("O saldo atualizado é R$" + saldo);
            } else if (numero_digitado == 3) {
                System.out.println("Quanto você quer transferir? R$");
                transferido = sc.nextInt();
                    if (transferido > saldo) {
                        System.out.println("Não há saldo suficiente para fazer a transferência.");
                    } else {
                        saldo -= transferido;
                        System.out.println("O saldo atualizado é R$" + saldo);
                    }
            } else if (numero_digitado == 4) {
                System.out.println("Saiu.");
            } else {
                System.out.println("Erro. Digite uma opção válida.");
            }

        }

        sc.close();
    }
}