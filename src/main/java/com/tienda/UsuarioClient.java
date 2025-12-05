package com.tienda;



import java.net.URI;
import java.net.http.*;
import java.util.Scanner;

public class UsuarioClient {

    private static final String BASE_URL = "http://localhost:8080/api/usuarios";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final Scanner sc = new Scanner(System.in);

    // LISTAR
    public static void listar() throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== LISTA DE USUARIOS =====");
        System.out.println(res.body());
    }

    // CREAR
    public static void crear() throws Exception {
        System.out.println("Nombre:");
        String nombre = sc.nextLine();

        System.out.println("Correo:");
        String correo = sc.nextLine();

        String json = """
               {
                 "nombre":"%s",
                 "correo":"%s"
               }
               """.formatted(nombre, correo);

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== USUARIO CREADO =====");
        System.out.println(res.body());
    }

    // OBTENER POR ID
    public static void obtener() throws Exception {
        System.out.println("Ingrese ID:");
        Long id = Long.valueOf(sc.nextLine());

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + "/" + id))
                .GET()
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== USUARIO =====");
        System.out.println(res.body());
    }

    // ACTUALIZAR
    public static void actualizar() throws Exception {
        System.out.println("ID a actualizar:");
        Long id = Long.valueOf(sc.nextLine());

        System.out.println("Nuevo nombre:");
        String nombre = sc.nextLine();

        System.out.println("Nuevo correo:");
        String correo = sc.nextLine();

        String json = """
               {
                 "nombre":"%s",
                 "correo":"%s"
               }
               """.formatted(nombre, correo);

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== USUARIO ACTUALIZADO =====");
        System.out.println(res.body());
    }

    // ELIMINAR
    public static void eliminar() throws Exception {
        System.out.println("ID a eliminar:");
        Long id = Long.valueOf(sc.nextLine());

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + "/" + id))
                .DELETE()
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== USUARIO ELIMINADO =====");
        System.out.println("Status: " + res.statusCode());
    }
}
