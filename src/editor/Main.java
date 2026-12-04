package editor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        Scanner in = new Scanner(System.in);
        boolean rodando = true;

        while (rodando) {
            System.out.println("\nTexto atual: \"" + editor.getDocumento().getConteudo() + "\"");
            System.out.println("1-Inserir  2-Apagar  3-Desfazer  4-Refazer  5-Colar com espaço  0-Sair");
            System.out.print("> ");
            String opcao = in.nextLine().trim();

            try {
                switch (opcao) {
                    case "1" -> {
                        System.out.print("Posição: ");
                        int pos = Integer.parseInt(in.nextLine().trim());
                        System.out.print("Texto: ");
                        editor.inserir(pos, in.nextLine());
                    }
                    case "2" -> {
                        System.out.print("Início: ");
                        int ini = Integer.parseInt(in.nextLine().trim());
                        System.out.print("Fim: ");
                        editor.apagar(ini, Integer.parseInt(in.nextLine().trim()));
                    }
                    case "3" -> System.out.println(editor.desfazer() ? "Desfeito." : "Nada a desfazer.");
                    case "4" -> System.out.println(editor.refazer() ? "Refeito." : "Nada a refazer.");
                    case "5" -> {
                        System.out.print("Posição: ");
                        int pos = Integer.parseInt(in.nextLine().trim());
                        System.out.print("Texto: ");
                        editor.colarComEspaco(pos, in.nextLine());
                    }
                    case "0" -> rodando = false;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                System.out.println("Entrada ou posição inválida.");
            }
        }
    }
}