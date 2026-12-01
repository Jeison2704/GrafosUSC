
import java.util.*;

public class Main {

   
public static <E> void BFS(
        Grafo_MA<E> grafo,
        Nodo<E> inicio) {

    Queue<Nodo<E>> cola = new LinkedList<>();
    Set<Nodo<E>> visitados = new HashSet<>();

    cola.add(inicio);
    visitados.add(inicio);

    int contador = 1;

    System.out.println("\n==================================");
    System.out.println("   RECORRIDO BFS - CIUDADES");
    System.out.println("==================================");

    System.out.println("Ciudad inicial: " + inicio.getDato());
    System.out.println("\nOrden de visita:");

    while (!cola.isEmpty()) {

        Nodo<E> actual = cola.poll();

        System.out.println("\nVisita #" + contador);
        System.out.println("Ciudad actual: " + actual.getDato());

        for (Nodo<E> vecino : grafo.obtenerNodos()) {

            if (grafo.existeArista(actual, vecino)
                    && !visitados.contains(vecino)) {

                visitados.add(vecino);
                cola.add(vecino);

                System.out.println(
                    "  -> Nueva ciudad encontrada: "
                    + vecino.getDato());
            }
        }

        contador++;
    }

    System.out.println("\n==================================");
    System.out.println("   FIN DEL RECORRIDO BFS");
    System.out.println("==================================");
}


    public static void main(String[] args) {

        // Crear grafo no dirigido
        Grafo_MA<String> grafo =
                new Grafo_MA<>(false);

        // Crear ciudades
        Nodo<String> bogota =
                grafo.agregarNodo(1, "Bogota");

        Nodo<String> medellin =
                grafo.agregarNodo(2, "Medellin");

        Nodo<String> cali =
                grafo.agregarNodo(3, "Cali");

        Nodo<String> cartagena =
                grafo.agregarNodo(4, "Cartagena");

        Nodo<String> pereira =
                grafo.agregarNodo(5, "Pereira");

        // Crear conexiones entre ciudades
        grafo.agregarArista(bogota, medellin);
        grafo.agregarArista(bogota, cali);
        grafo.agregarArista(medellin, cartagena);
        grafo.agregarArista(cali, pereira);
        grafo.agregarArista(pereira, cartagena);

        // Mostrar matriz
        grafo.mostrarGrafo();

        // Ejecutar BFS desde Bogota
        BFS(grafo, bogota);
    }
}
