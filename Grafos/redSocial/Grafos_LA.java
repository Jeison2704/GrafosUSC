
import java.util.*;

public class Grafos_LA<E> {

    private Map<Nodo<E>, List<Nodo<E>>> lista;

    public Grafos_LA() {
        lista = new LinkedHashMap<>();
    }

    // Agregar usuario
    public void agregarNodo(Nodo<E> nodo) {
        lista.putIfAbsent(nodo, new ArrayList<>());
    }

    // Crear usuario
    public Nodo<E> agregarNodo(int id, E dato) {

        Nodo<E> nodo = new Nodo<>(id, dato);

        agregarNodo(nodo);

        return nodo;
    }

    // Agregar amistad mutua
    public void agregarArista(
            Nodo<E> origen,
            Nodo<E> destino) {

        if (!lista.containsKey(origen)
                || !lista.containsKey(destino)) {

            throw new IllegalArgumentException(
                "Los usuarios deben existir");
        }

        if (!lista.get(origen).contains(destino)) {
            lista.get(origen).add(destino);
        }

        if (!lista.get(destino).contains(origen)) {
            lista.get(destino).add(origen);
        }
    }

    // Obtener amigos
    public List<Nodo<E>> obtenerVecinos(Nodo<E> nodo) {

        return Collections.unmodifiableList(
            lista.getOrDefault(nodo, Collections.emptyList()));
    }

    // Mostrar amistades
    public void mostrarGrafo() {

        System.out.println("\nRED SOCIAL - AMISTADES");

        for (Nodo<E> nodo : lista.keySet()) {

            System.out.print(nodo.getDato() + " es amigo de: ");

            for (Nodo<E> amigo : lista.get(nodo)) {
                System.out.print(amigo.getDato() + " ");
            }

            System.out.println();
        }
    }
}
