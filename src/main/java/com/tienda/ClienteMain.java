package com.tienda;


import java.util.Scanner;

public class ClienteMain {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n===== CLIENTE API =====");
            System.out.println("1. CRUD Usuarios");
            System.out.println("2. CRUD Artículos");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> menuUsuarios();
                case 2 -> menuArticulos();
            }
        } while (op != 0);
    }

    private static void menuUsuarios() throws Exception {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- Usuarios ---");
            System.out.println("1. Listar");
            System.out.println("2. Crear");
            System.out.println("3. Obtener por ID");
            System.out.println("4. Actualizar");
            System.out.println("5. Eliminar");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> UsuarioClient.listar();
                case 2 -> UsuarioClient.crear();
                case 3 -> UsuarioClient.obtener();
                case 4 -> UsuarioClient.actualizar();
                case 5 -> UsuarioClient.eliminar();
            }
        } while (op != 0);
    }

    private static void menuArticulos() throws Exception {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n--- Artículos ---");
            System.out.println("1. Listar");
            System.out.println("2. Crear");
            System.out.println("3. Obtener por ID");
            System.out.println("4. Actualizar");
            System.out.println("5. Eliminar");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> ArticuloClient.listar();
                case 2 -> ArticuloClient.crear();
                case 3 -> ArticuloClient.obtener();
                case 4 -> ArticuloClient.actualizar();
                case 5 -> ArticuloClient.eliminar();
            }
        } while (op != 0);
    }
}
