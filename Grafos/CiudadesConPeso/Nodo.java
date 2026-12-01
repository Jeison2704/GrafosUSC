
public class Nodo<E> {

    private int id;
    private E dato;

    // Constructor
    public Nodo(int id, E dato) {
        this.id = id;
        this.dato = dato;
    }

    // Obtener identificador
    public int getId() {
        return id;
    }

    // Obtener dato
    public E getDato() {
        return dato;
    }

    // Modificar dato
    public void setDato(E dato) {
        this.dato = dato;
    }

    @Override
    public String toString() {
        return dato.toString();
    }

    // Comparar nodos mediante su ID
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Nodo<?> otro = (Nodo<?>) obj;

        return id == otro.id;
    }

    // Generar código hash
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
