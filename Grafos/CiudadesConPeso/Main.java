
public class Main {

    public static void main(String[] args) {

        // Crear grafo dirigido
        // Los precios pueden ser diferentes
        // en cada sentido
        Grafo_LA<String> grafo = new Grafo_LA<>(true);

        // ==================================
        // CREAR CIUDADES
        // ==================================

        Nodo<String> cali =
            grafo.agregarNodo(1, "Cali");

        Nodo<String> palmira =
            grafo.agregarNodo(2, "Palmira");

        Nodo<String> buga =
            grafo.agregarNodo(3, "Buga");

        Nodo<String> tulua =
            grafo.agregarNodo(4, "Tulua");

        Nodo<String> armenia =
            grafo.agregarNodo(5, "Armenia");


        // ==================================
        // CONEXIONES Y PRECIOS DE ENVIO
        // ==================================

        // Cali - Palmira
        grafo.agregarArista(cali, palmira, 15000);
        grafo.agregarArista(palmira, cali, 18000);

        // Cali - Buga
        grafo.agregarArista(cali, buga, 25000);
        grafo.agregarArista(buga, cali, 28000);

        // Palmira - Buga
        grafo.agregarArista(palmira, buga, 12000);
        grafo.agregarArista(buga, palmira, 14000);

        // Buga - Tulua
        grafo.agregarArista(buga, tulua, 16000);
        grafo.agregarArista(tulua, buga, 19000);

        // Tulua - Armenia
        grafo.agregarArista(tulua, armenia, 35000);
        grafo.agregarArista(armenia, tulua, 38000);

        // Buga - Armenia
        grafo.agregarArista(buga, armenia, 45000);
        grafo.agregarArista(armenia, buga, 42000);


        // ==================================
        // MOSTRAR GRAFO
        // ==================================

        System.out.println("================================");
        System.out.println("   CONECTIVIDAD ENTRE CIUDADES");
        System.out.println("================================");

        grafo.mostrarGrafo();

        System.out.println("\nCantidad de ciudades: "
                + grafo.cantidadNodos());


        // ==================================
        // EJECUTAR DIJKSTRA
        // ==================================

        System.out.println("\n================================");
        System.out.println("     ENVIO DE PAQUETES");
        System.out.println("================================");

        // Ciudad de origen y destino
        Nodo<String> origen = cali;
        Nodo<String> destino = armenia;

        // Buscar ruta económica
     Grafo_LA.ResultadoDijkstra<String> resultado =
        grafo.dijkstra(origen, destino);


        // ==================================
        // MOSTRAR RESULTADO
        // ==================================

        System.out.println("\nCiudad de origen: "
                + origen.getDato());

        System.out.println("Ciudad de destino: "
                + destino.getDato());

        if (resultado.getRuta().isEmpty()) {

            System.out.println(
                "No existe una ruta disponible."
            );

        } else {

            System.out.println("\nRuta mas economica:");

            for (int i = 0;
                 i < resultado.getRuta().size();
                 i++) {

                System.out.print(
                    resultado.getRuta().get(i).getDato()
                );

                if (i < resultado.getRuta().size() - 1) {
                    System.out.print(" -> ");
                }
            }

            System.out.println();

            System.out.printf(
                "\nCosto total del envio: $%,.0f COP%n",
                resultado.getCostoTotal()
            );
        }
    }
}
