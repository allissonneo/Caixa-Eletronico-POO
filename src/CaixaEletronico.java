import java.util.InputMismatchException;
import java.util.Scanner;

public class CaixaEletronico {
    private Conta conta;
    private Scanner input;

    CaixaEletronico(double saldoInicial) {
        conta = new Conta(saldoInicial);
        input = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao = 0;
        do {
            try {
                System.out.println("===========CAIXA ELETRÔNICO==========");
                System.out.println("1 - Consultar Saldo");
                System.out.println("2 - Sacar");
                System.out.println("3 - Depositar");
                System.out.println("4 - SAIR");
                System.out.println("Escolha uma opção...");
                opcao = input.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.println("Saldo atual: " + conta.getSaldo());
                        break;
                    case 2:
                        sacar();
                        break;
                    case 3:
                        depositar();
                        break;
                    case 4:
                        System.out.println("Encerrando...");
                        break;
                    default:
                        System.out.println("Opção Inválida!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro! Entrada inválida, digite um número!");
                input.nextLine();
            } catch (SaldoInsuficienteException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 4);
        input.close();
        System.out.println("Sessão Finalizada!");
    }

    ;

    private void sacar() throws SaldoInsuficienteException {
        System.out.println("Valor do saque: ");
        double valor = input.nextDouble();
        conta.sacar(valor);
        System.out.println("Saque realizado com sucesso!");
        System.out.println("Seu novo saldo é de: " + conta.getSaldo());
    }

    ;

    private void depositar() {
        System.out.println(" Valor do depósito: ");
        double valor = input.nextDouble();
        conta.depositar(valor);
        System.out.println("Depósito feito com sucesso!");
        System.out.println("Seu novo saldo é: R$" + conta.getSaldo());
    }

    ;


}
