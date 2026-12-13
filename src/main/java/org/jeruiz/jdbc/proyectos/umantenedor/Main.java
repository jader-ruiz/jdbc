package org.jeruiz.jdbc.proyectos.umantenedor;

import org.jeruiz.jdbc.proyectos.umantenedor.model.Usuario;
import org.jeruiz.jdbc.proyectos.umantenedor.repo.Repo;
import org.jeruiz.jdbc.proyectos.umantenedor.repo.UsuarioRepo;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Repo<Usuario> repo = new UsuarioRepo();
        Scanner sc = new Scanner(System.in);

        Map<Integer, Runnable> menu = new HashMap<>();

        menu.put(1, () -> repo.listar().forEach(System.out::println));

        menu.put(2, () -> {
            System.out.print("ID del usuario: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.println(repo.porId(id));
        });

        menu.put(3, () -> crearOActualizar(sc, repo));
        menu.put(4, () -> eliminar(sc,repo));

        while (true){
            System.out.println("\n1. Listar | 2. Buscar por ID | 3. Guardar | 4. Eliminar | 5. Salir");
            System.out.print("Opción: ");
            int opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 5) break;
            menu.getOrDefault(opcion, () -> System.out.println("Opción no válida")).run();
        }
    }

    static void crearOActualizar(Scanner sc, Repo<Usuario> repo){
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.println("Actualizar? 1: Si, 2: No");
        int j = Integer.parseInt(sc.nextLine());
        if(j == 1){
            System.out.print("Id: ");
            int id = Integer.parseInt(sc.nextLine());
            Usuario u = new Usuario(id,username,password,email);
            repo.guardar(u);
        }else if(j == 2){
            Usuario u = new Usuario(username,password,email);
            repo.guardar(u);
        }else{
            System.out.println("Incorrecto");
        }

    }

    static void eliminar(Scanner sc, Repo<Usuario> repo){
        System.out.print("Ingrese el id: ");
        int id = Integer.parseInt(sc.nextLine());
        repo.eliminar(id);
    }
}
