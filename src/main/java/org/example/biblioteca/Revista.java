package org.example.biblioteca;

public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;

    // Constructor sin parámetros
    public Revista() {
    }

    // Constructor con parámetros
    public Revista(String titulo, String autor, int año, int numeroEdicion) {
        super(titulo, autor, año);
        this.numeroEdicion = numeroEdicion;
    }

    // Getter y setter
    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de Edición: " + numeroEdicion);
        System.out.println("-----------------");
    }
}
