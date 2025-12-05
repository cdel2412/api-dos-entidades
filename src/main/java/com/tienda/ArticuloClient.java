package com.tienda;



import java.net.URI;
import java.net.http.*;
import java.util.Scanner;

public class ArticuloClient {

    private static final String BASE_URL = "http://localhost:8080/api/articulos";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final Scanner sc = new Scanner(System.in);

    // LISTAR
    public static void listar() throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== LISTA DE ARTÍCULOS =====");
        System.out.println(res.body());
    }

    // CREAR
    public static void crear() throws Exception {
        System.out.println("Nombre artículo:");
        String nombre = sc.nextLine();

        System.out.println("Precio:");
        Double precio = Double.valueOf(sc.nextLine());

        System.out.println("ID del Usuario dueño:");
        Long usuarioId = Long.valueOf(sc.nextLine());

        String json = """
               {
                 "nombre":"%s",
                 "precio":%s,
                 "usuario":{"id":%s}
               }
               """.formatted(nombre, precio, usuarioId);

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== ARTÍCULO CREADO =====");
        System.out.println(res.body());
    }

    // OBTENER POR ID
    public static void obtener() throws Exception {
        System.out.println("ID del artículo:");
        Long id = Long.valueOf(sc.nextLine());

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + "/" + id))
                .GET()
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== ARTÍCULO =====");
        System.out.println(res.body());
    }

    // ACTUALIZAR
    public static void actualizar() throws Exception {
        System.out.println("ID a actualizar:");
        Long id = Long.valueOf(sc.nextLine());

        System.out.println("Nuevo nombre:");
        String nombre = sc.nextLine();

        System.out.println("Nuevo precio:");
        Double precio = Double.valueOf(sc.nextLine());

        System.out.println("Nuevo ID de usuario:");
        Long usuarioId = Long.valueOf(sc.nextLine());

        String json = """
               {
                 "nombre":"%s",
                 "precio":%s,
                 "usuario":{"id":%s}
               }
               """.formatted(nombre, precio, usuarioId);

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(BASE_URL + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n===== ARTÍCULO ACTUALIZADO =====");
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
        System.out.println("\n===== ARTÍCULO ELIMINADO =====");
        System.out.println("Status: " + res.statusCode());
    }
}
