package impl;

public class Persona {
	
	private int dni;
	private String nombre;
	
	
	public int getDni() {
		return dni;
	}
	public void setDni(int dni) {
		this.dni = dni;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Persona(int dni, String nombre) {
		super();
		this.dni = dni;
		this.nombre = nombre;
	}
	
	@Override
	public String toString() {
		return this.nombre; // Simple y limpio
	}
	
	
    // --- CAMBIO 4: CRÍTICO para el Grafo ---
	
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Persona otraPersona = (Persona) obj;
        return this.dni == otraPersona.dni; // Comparamos por DNI
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(this.dni); // Hash basado en DNI
    }
}
