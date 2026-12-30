package loiane.aula20;

import java.util.Scanner;

public class Ex05AgendaAnual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][][] agenda = new String[12][31][8];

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
                System.out.print("Mes (1-12), Dia (1-31) e Hora (1-8): ");
                if (!sc.hasNextInt()) break;
                int mes = sc.nextInt();
                if (!sc.hasNextInt()) break;
                int dia = sc.nextInt();
                if (!sc.hasNextInt()) break;
                int hora = sc.nextInt();
                sc.nextLine();
                if (mes < 1 || mes > 12 || dia < 1 || dia > 31 || hora < 1 || hora > 8) {
                    System.out.println("Data/hora invalida.");
                    continue;
                }
                if (op == 1) {
                    System.out.print("Compromisso: ");
                    if (!sc.hasNextLine()) break;
                    agenda[mes - 1][dia - 1][hora - 1] = sc.nextLine();
                    System.out.println("Compromisso salvo.");
                } else {
                    String c = agenda[mes - 1][dia - 1][hora - 1];
                    System.out.println("Compromisso: " + (c == null ? "(vazio)" : c));
                }
            }
        }
    }
}
