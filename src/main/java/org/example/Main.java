package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static List<Cliente> clientes = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int idAtual = 1;

    public static void main(String[] args) {

    }
    static void criar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        Cliente cliente = new Cliente(idAtual++, nome);
        clientes.add(cliente);

        System.out.println("Cliente criado!");
    }

    static void listar() {
        for (Cliente c : clientes) {
            System.out.println(c.getId() + " - " + c.getNome());
        }
    }

    static void atualizar() {
        listar();
        System.out.print("ID do cliente: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Cliente c : clientes) {
            if (c.getId() == id) {
                System.out.print("Novo nome: ");
                c.setNome(scanner.nextLine());
                System.out.println("Atualizado!");
                return;
            }
        }

        System.out.println("Cliente não encontrado.");
    }

    static void deletar() {
        listar();
        System.out.print("ID do cliente: ");
        int id = scanner.nextInt();

        clientes.removeIf(c -> c.getId() == id);
        System.out.println("Removido!");
    }
}
