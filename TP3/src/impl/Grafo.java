package impl;

import java.util.*;
import interfaces.IGrafo;
import interfaces.INodo;

public class Grafo<T> implements IGrafo<T> {
    
    private Map<T, Nodo<T>> nodos = new HashMap<>();
    


    public void agregarNodo(T dato) {
       
        nodos.putIfAbsent(dato, new Nodo<T>(dato));
    }

    @Override
    public void agregarArista(T origen, T destino) {
       
        this.agregarNodo(origen);
        this.agregarNodo(destino);
        
        
        Nodo<T> nodoOrigen = nodos.get(origen);
        Nodo<T> nodoDestino = nodos.get(destino);
        
   
        nodoOrigen.agregarVecino(nodoDestino);
        nodoDestino.agregarVecino(nodoOrigen);
    }

    @Override
    public void mostrarMatrizAdyacencia() {
        System.out.println("--- Matriz de Adyacencia ---");
        
       
        List<T> claves = new ArrayList<>(nodos.keySet());
        
       
        System.out.print("     ");
        for (T clave : claves) System.out.printf(" [%.3s] ", clave.toString());
        System.out.println();

        
        for (T i : claves) {
            System.out.printf("[%.3s] ", i.toString());
            
            Nodo<T> nodoI = nodos.get(i);
            
            for (T j : claves) {
                Nodo<T> nodoJ = nodos.get(j);
               
                System.out.print(nodoI.getVecinos().contains(nodoJ) ? "   1    " : "   0    ");
            }
            System.out.println();
        }
    }
    


    @Override
    public void mostrarListaAdyacencia() {
        System.out.println("--- Lista de Adyacencia ---");
        for (Map.Entry<T, Nodo<T>> entrada : nodos.entrySet()) {
            
            System.out.print(entrada.getKey().toString() + ": ");
            
            List<INodo<T>> vecinos = entrada.getValue().getVecinos();
            
            for (INodo<T> vecino : vecinos) {
       
                System.out.print(vecino.getDato().toString() + " "); 
            }
            System.out.println();
        }
    }

    @Override
    public void bfs(T inicio) {
        if (!nodos.containsKey(inicio)) return;

        
        Set<T> visitados = new HashSet<>();
        Queue<Nodo<T>> cola = new LinkedList<>(); 

        Nodo<T> nodoInicio = nodos.get(inicio);
        cola.add(nodoInicio);
        visitados.add(inicio);

        System.out.println("Recorrido BFS:");
        while (!cola.isEmpty()) {
            Nodo<T> actual = cola.poll();
            System.out.print(actual.getDato() + " ");

            for (INodo<T> vecino : actual.getVecinos()) {
                
                if (!visitados.contains(vecino.getDato())) {
                    visitados.add(vecino.getDato());
                 
                    cola.add((Nodo<T>) vecino); 
                }
            }
        }
        System.out.println();
    }
    

    @Override
    public void dfs(T inicio) {
        if (!nodos.containsKey(inicio)) return;

        Set<T> visitados = new HashSet<>(); 
        System.out.println("Recorrido DFS:");
        dfsRec(nodos.get(inicio), visitados);
        System.out.println();
    }

    private void dfsRec(Nodo<T> actual, Set<T> visitados) {
        visitados.add(actual.getDato()); 
        System.out.print(actual.getDato() + " "); 
        
        List<INodo<T>> vecinos = actual.getVecinos();
        
        for (int i = vecinos.size() - 1; i >= 0; i--) {
            INodo<T> vecino = vecinos.get(i);
            if (!visitados.contains(vecino.getDato())) {
                dfsRec((Nodo<T>) vecino, visitados);
            }
        }
    }
    
}