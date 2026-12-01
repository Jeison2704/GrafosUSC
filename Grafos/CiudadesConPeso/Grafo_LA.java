
import java.util.*;

public class Grafo_LA<E> {

    // Clase interna para representar una arista
    public static class Arista<E> {

        private Nodo<E> destino;
        private double peso;

        public Arista(Nodo<E> destino, double peso) {
            this.destino = destino;
            this.peso = peso;
        }

        public Nodo<E> getDestino() {
            return destino;
        }

        public double getPeso() {
            return peso;
        }

        @Override
        public String toString() {
            return destino.getDato() + "(" + peso + ")";
        }
    }

    // Lista de adyacencia
    private Map<Nodo<E>, List<Arista<E>>> adyacencias;

    // Indica si el grafo es dirigido
    private boolean dirigido;

    public Grafo_LA(boolean dirigido) {

        this.dirigido = dirigido;

        adyacencias = new LinkedHashMap<>();
    }

    // Agregar nodo
    public void agregarNodo(Nodo<E> nodo) {

        if (!adyacencias.containsKey(nodo)) {
            adyacencias.put(nodo, new ArrayList<>());
        }
    }

    // Crear nodo directamente
    public Nodo<E> agregarNodo(int id, E dato) {

        Nodo<E> nodo = new Nodo<>(id, dato);

        agregarNodo(nodo);

        return nodo;
    }

    // Crear arista
    public void agregarArista(
            Nodo<E> origen,
            Nodo<E> destino,
            double peso) {

        if (!adyacencias.containsKey(origen) ||
            !adyacencias.containsKey(destino)) {

            throw new IllegalArgumentException(
                "Los nodos deben existir previamente");
        }

        adyacencias.get(origen).add(
            new Arista<>(destino, peso));

        // Si el grafo no es dirigido,
        // agregar conexión inversa
        if (!dirigido) {

            adyacencias.get(destino).add(
                new Arista<>(origen, peso));
        }
    }

    // Arista sin peso
    public void agregarArista(
            Nodo<E> origen,
            Nodo<E> destino) {

        agregarArista(origen, destino, 1.0);
    }

    // Consultar vecinos
    public List<Arista<E>> obtenerVecinos(Nodo<E> nodo) {

        if (!adyacencias.containsKey(nodo)) {
            return Collections.emptyList();
        }

        return Collections.unmodifiableList(
            adyacencias.get(nodo));
    }

    // Consultar nodos
    public Set<Nodo<E>> obtenerNodos() {

        return Collections.unmodifiableSet(
            adyacencias.keySet());
    }

    // Cantidad de nodos
    public int cantidadNodos() {
        return adyacencias.size();
    }

    // Mostrar grafo
    public void mostrarGrafo() {

        System.out.println("Grafo mediante listas:");

        for (Nodo<E> nodo : adyacencias.keySet()) {

            System.out.print(nodo.getDato() + " -> ");

            for (Arista<E> arista :
                    adyacencias.get(nodo)) {

                System.out.print(arista + " ");
            }

            System.out.println();
        }
    }

    // ==========================================
    // ALGORITMO DE DIJKSTRA
    // ==========================================

    // Clase auxiliar para la cola de prioridad
    private static class Estado<E> {

        Nodo<E> nodo;
        double distancia;

        public Estado(Nodo<E> nodo, double distancia) {

            this.nodo = nodo;
            this.distancia = distancia;
        }
    }

    // Clase que almacena el resultado
    public static class ResultadoDijkstra<E> {

        private List<Nodo<E>> ruta;
        private double costoTotal;

        public ResultadoDijkstra(
                List<Nodo<E>> ruta,
                double costoTotal) {

            this.ruta = ruta;
            this.costoTotal = costoTotal;
        }

        public List<Nodo<E>> getRuta() {
            return Collections.unmodifiableList(ruta);
        }

        public double getCostoTotal() {
            return costoTotal;
        }
    }

    // Método Dijkstra
    public ResultadoDijkstra<E> dijkstra(
            Nodo<E> origen,
            Nodo<E> destino) {

        // Verificar existencia de los nodos
        if (!adyacencias.containsKey(origen) ||
            !adyacencias.containsKey(destino)) {

            throw new IllegalArgumentException(
                "Los nodos deben existir en el grafo");
        }

        // Dijkstra no permite pesos negativos
        for (List<Arista<E>> lista : adyacencias.values()) {

            for (Arista<E> arista : lista) {

                if (arista.getPeso() < 0) {

                    throw new IllegalArgumentException(
                        "Dijkstra no admite pesos negativos");
                }
            }
        }

        // Almacenar distancias
        Map<Nodo<E>, Double> distancias = new HashMap<>();

        // Almacenar nodos anteriores
        Map<Nodo<E>, Nodo<E>> anteriores = new HashMap<>();

        // Cola de prioridad
        PriorityQueue<Estado<E>> cola =
            new PriorityQueue<>(
                Comparator.comparingDouble(e -> e.distancia)
            );

        // Inicializar distancias
        for (Nodo<E> nodo : adyacencias.keySet()) {

            distancias.put(
                nodo,
                Double.POSITIVE_INFINITY
            );
        }

        // Distancia del origen
        distancias.put(origen, 0.0);

        cola.add(new Estado<>(origen, 0.0));

        // Recorrer el grafo
        while (!cola.isEmpty()) {

            Estado<E> actual = cola.poll();

            Nodo<E> nodoActual = actual.nodo;

            // Ignorar estados desactualizados
            if (actual.distancia >
                    distancias.get(nodoActual)) {

                continue;
            }

            // Si llegamos al destino
            if (nodoActual.equals(destino)) {
                break;
            }

            // Revisar vecinos
            for (Arista<E> arista :
                    adyacencias.get(nodoActual)) {

                Nodo<E> vecino = arista.getDestino();

                double peso = arista.getPeso();

                // Calcular nuevo costo
                double nuevaDistancia =
                    distancias.get(nodoActual) + peso;

                // Comparar costos
                if (nuevaDistancia < distancias.get(vecino)) {

                    distancias.put(
                        vecino,
                        nuevaDistancia
                    );

                    anteriores.put(
                        vecino,
                        nodoActual
                    );

                    cola.add(
                        new Estado<>(vecino, nuevaDistancia)
                    );
                }
            }
        }

        // Verificar si existe una ruta
        if (distancias.get(destino) ==
                Double.POSITIVE_INFINITY) {

            return new ResultadoDijkstra<>(
                new ArrayList<>(),
                Double.POSITIVE_INFINITY
            );
        }

        // Reconstruir ruta
        List<Nodo<E>> ruta = new ArrayList<>();

        Nodo<E> actual = destino;

        while (actual != null) {

            ruta.add(actual);

            actual = anteriores.get(actual);
        }

        // Invertir para comenzar desde el origen
        Collections.reverse(ruta);

        // Retornar resultado
        return new ResultadoDijkstra<>(
            ruta,
            distancias.get(destino)
        );
    }
}
