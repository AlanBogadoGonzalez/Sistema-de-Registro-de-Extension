
package Persistencia;

import java.util.ArrayList;
import java.util.List;

public class GestorGenerico<T> {
    private List<T> lista;

    public GestorGenerico() {
        this.lista = new ArrayList<>();
    }

    public void agregar(T elemento) {
        this.lista.add(elemento);
    }

    public List<T> obtenerLista() {
        return this.lista;
    }

    public void reemplazarLista(List<T> nuevaLista) {
        this.lista = nuevaLista;
    }
}