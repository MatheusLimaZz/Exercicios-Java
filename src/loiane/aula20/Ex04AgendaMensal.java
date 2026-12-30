package loiane.aula20;

import java.util.Scanner;

public class Ex04AgendaMensal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] agenda = new String[31][24];

        while (true) {
            System.out.println("1 - Agendar | 2 - Consultar | 0 - Sair");
            if (!sc.hasNextInt()) {
                break;
            }
            int op = sc.nextInt();
            if (op == 0) {
                break;
            }
            if (op == 1 || op == 2) {
                System.out.print("Dia (1-31) e Hora (0-23): ");
                if (!sc.hasNextInt()) break;
                int dia = sc.nextInt();
                if (!sc.hasNextInt()) break;
                int hora = sc.nextInt();
                sc.nextLine();
                if (dia < 1 || dia > 31 || hora < 0 || hora > 23) {
                    System.out.println("Dia ou hora invalida.");
                    continue;
                }
                if (op == 1) {
                    System.out.print("Compromisso: ");
                    if (!sc.hasNextLine()) break;
                    agenda[dia - 1][hora] = sc.nextLine();
                    System.out.println("Compromisso salvo.");
                } else {
                    String c = agenda[dia - 1][hora];
                    System.out.println("Compromisso: " + (c == null ? "(vazio)" : c));
                }
            }
        }
    }
}
