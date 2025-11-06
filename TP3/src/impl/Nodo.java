package impl;

import java.util.ArrayList;
import java.util.List;
import interfaces.INodo;

/**
 * Implementación genérica de un Nodo (Vértice).
 * @param <T> El tipo de dato a almacenar.
 */
public class Nodo<T> implements INodo<T> {
    
    private T dato; // Antes 'int valor'
    private List<INodo<T>> vecinos; // Antes 'List<INodo>'

    public Nodo(T dato) {
        this.dato = dato;
        // Importante inicializar la lista genérica
        this.vecinos = new ArrayList<INodo<T>>(); 
    }

    @Override
    public T getDato() { // Antes 'getValor'
        return dato;
    }

    @Override
    public void setDato(T dato) { // Antes 'setValor'
        this.dato = dato;
    }

    @Override
    public void agregarVecino(INodo<T> vecino) {
        if (!vecinos.contains(vecino)) {
            vecinos.add(vecino);
        }
    }
    
    @Override
    public List<INodo<T>> getVecinos() {
        return vecinos;
    }

    /**
     * Sobreescribimos toString() para que sea más fácil
     * imprimir la lista de adyacencia.
     */
    @Override
    public String toString() {
        // Devuelve solo el dato, para que 'vecino.getDato()' no sea necesario
        return this.dato.toString(); 
    }

    /**
     * ¡CRÍTICO! Para que 'Map.containsKey(dato)' y 'List.contains(vecino)'
     * funcionen correctamente con objetos (como Persona),
     * debemos definir qué hace a un Nodo igual a otro.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // Dos nodos son iguales si sus *datos* son iguales.
        Nodo<?> otroNodo = (Nodo<?>) obj;
        return this.dato != null ? this.dato.equals(otroNodo.dato) : otroNodo.dato == null;
    }

    @Override
    public int hashCode() {
        // El hashCode debe basarse en el mismo atributo de equals()
        return this.dato != null ? this.dato.hashCode() : 0;
    }
}