
import java.util.*;

public class Main {

    public static <E> void DFS(
            Grafos_LA<E> grafo,
            Nodo<E> inicio) {

        Set<Nodo<E>> visitados = new HashSet<>();

        int[] contador = {0};

        System.out.println("\n================================");
        System.out.println("   RED SOCIAL - RECORRIDO DFS");
        System.out.println("================================");

        System.out.println(
            "Usuario inicial: " + inicio.getDato());

        DFSRecursivo(grafo, inicio, visitados, contador);

        System.out.println("\n================================");
        System.out.println("       FIN DEL RECORRIDO");
        System.out.println("================================");
    }

    public static <E> void DFSRecursivo(
            Grafos_LA<E> grafo,
            Nodo<E> actual,
            Set<Nodo<E>> visitados,
            int[] contador) {

        visitados.add(actual);
        contador[0]++;

        System.out.println(
            "\nVisita #" + contador[0]);

        System.out.println(
            "Usuario visitado: " + actual.getDato());

        for (Nodo<E> amigo : grafo.obtenerVecinos(actual)) {

            if (!visitados.contains(amigo)) {

                System.out.println(
                    "  -> Amistad encontrada: "
                    + actual.getDato()
                    + " <-> " + amigo.getDato());

                DFSRecursivo(
                    grafo, amigo, visitados, contador);
            }
        }

        System.out.println(
            "Regresando desde: " + actual.getDato());
    }

    public static void main(String[] args) {

        Grafos_LA<String> redSocial = new Grafos_LA<>();

        // Crear usuarios
        Nodo<String> jeison =
                redSocial.agregarNodo(1, "Jeison");

        Nodo<String> carlos =
                redSocial.agregarNodo(2, "Carlos");

        Nodo<String> maria =
                redSocial.agregarNodo(3, "Maria");

        Nodo<String> andres =
                redSocial.agregarNodo(4, "Andres");

        Nodo<String> laura =
                redSocial.agregarNodo(5, "Laura");

        Nodo<String> sofia =
                redSocial.agregarNodo(6, "Sofia");

        // Crear amistades mutuas
        redSocial.agregarArista(jeison, carlos);
        redSocial.agregarArista(jeison, maria);
        redSocial.agregarArista(carlos, andres);
        redSocial.agregarArista(andres, laura);
        redSocial.agregarArista(maria, sofia);
        redSocial.agregarArista(sofia, carlos);

        // Mostrar red social
        redSocial.mostrarGrafo();

        // Ejecutar DFS desde Jeison
        DFS(redSocial, jeison);
    }
}
