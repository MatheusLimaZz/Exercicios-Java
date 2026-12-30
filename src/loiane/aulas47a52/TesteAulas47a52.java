package loiane.aulas47a52;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TesteAulas47a52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda(5);

        while (true) {
            System.out.println("1 - Consultar contato | 2 - Adicionar contato | 0 - Sair");
            try {
                if (!sc.hasNext()) break;
                int op = sc.nextInt();
                sc.nextLine();
                if (op == 0) break;
                if (op == 1) {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.println(agenda.consultarPorNome(nome));
                } else if (op == 2) {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();
                    agenda.adicionar(new Contato(nome, tel));
                    System.out.println("Contato adicionado.");
                } else {
                    System.out.println("Opcao invalida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida: informe um numero inteiro.");
                sc.nextLine();
            } catch (ContatoNaoExisteException | AgendaCheiaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
