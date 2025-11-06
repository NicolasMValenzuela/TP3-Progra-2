package test;
import interfaces.IGrafo;
import impl.Grafo;
import impl.Persona;


public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IGrafo<Persona> personas = new Grafo<Persona>();
		
		Persona p1 = new Persona(111, "Ana");
        Persona p2 = new Persona(222, "Beto");
        Persona p3 = new Persona(333, "Carla");
        Persona p4 = new Persona(444, "Dani");
        Persona p5 = new Persona(555, "Ema");
        Persona p6 = new Persona(666, "Fabi");
        Persona p7 = new Persona(777, "Santi");
        
        personas.agregarNodo(p1);
        personas.agregarNodo(p2);
        personas.agregarNodo(p3);
        personas.agregarNodo(p4);
        personas.agregarNodo(p5);
        personas.agregarNodo(p6);
        personas.agregarNodo(p7);
		
        
        personas.agregarArista(p1, p2); 
        personas.agregarArista(p1, p3); 
        
        personas.agregarArista(p2, p4); 
        
        personas.agregarArista(p3, p4); 
        personas.agregarArista(p3, p5); 
        
        personas.agregarArista(p5, p6); 
        
        
        System.out.println("\n--- PRUEBA DE VISUALIZACIÓN ---");
        personas.mostrarListaAdyacencia();
        System.out.println();
        personas.mostrarMatrizAdyacencia();
        
        System.out.println("\n--- PRUEBA DE RECORRIDOS (Iniciando desde 'Ana') ---");
        
        // Empezamos el recorrido desde Ana (p1)
        personas.bfs(p1);
        
        
        System.out.println();
        
        personas.dfs(p1);
        
        
        System.out.println("\n--- PRUEBA (Iniciando desde 'Santi', el nodo aislado) ---");
        personas.bfs(p7); // Debería imprimir solo "Santi"
        personas.dfs(p7); // Debería imprimir solo "Santi"

        System.out.println("\n--- FIN DEL TEST ---");
	}

}
