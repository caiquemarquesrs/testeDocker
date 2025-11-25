import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<String> lista = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  Aplicação Java - Gerenciador de Lista");
        System.out.println("==============================================\n");

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 4);

        scanner.close();
        System.out.println("\nEncerrando aplicação... Até logo!");
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Adicionar item à lista");
        System.out.println("2. Listar todos os itens");
        System.out.println("3. Remover item por índice");
        System.out.println("4. Sair");
        System.out.print("\nEscolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                adicionarItem();
                break;
            case 2:
                listarItens();
                break;
            case 3:
                removerItem();
                break;
            case 4:
                break;
            default:
                System.out.println("\n❌ Opção inválida! Tente novamente.");
        }
    }

    private static void adicionarItem() {
        System.out.print("\nDigite o item a ser adicionado: ");
        String item = scanner.nextLine();

        if (item != null && !item.trim().isEmpty()) {
            lista.add(item);
            System.out.println("✅ Item '" + item + "' adicionado com sucesso!");
            System.out.println("Total de itens na lista: " + lista.size());
        } else {
            System.out.println("❌ Item vazio não pode ser adicionado!");
        }
    }

    private static void listarItens() {
        System.out.println("\n--- LISTA DE ITENS ---");

        if (lista.isEmpty()) {
            System.out.println("A lista está vazia.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println(i + ". " + lista.get(i));
            }
            System.out.println("\nTotal: " + lista.size() + " item(ns)");
        }
    }

    private static void removerItem() {
        if (lista.isEmpty()) {
            System.out.println("\n❌ A lista está vazia! Não há itens para remover.");
            return;
        }

        listarItens();
        System.out.print("\nDigite o índice do item a ser removido: ");

        try {
            int indice = Integer.parseInt(scanner.nextLine());

            if (indice >= 0 && indice < lista.size()) {
                String itemRemovido = lista.remove(indice);
                System.out.println("✅ Item '" + itemRemovido + "' removido com sucesso!");
                System.out.println("Total de itens na lista: " + lista.size());
            } else {
                System.out.println("❌ Índice inválido! Escolha entre 0 e " + (lista.size() - 1));
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Por favor, digite um número válido!");
        }
    }
}
