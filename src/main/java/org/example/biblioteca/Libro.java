package org.example.biblioteca;

public class Libro extends MaterialBiblioteca {
    private String genero;

    // Constructor sin parámetros
    public Libro() {
    }

    // Constructor con parámetros
    public Libro(String titulo, String autor, int año, String genero) {
        super(titulo, autor, año);
        this.genero = genero;
    }

    // Getter y setter
    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Género: " + genero);
        System.out.println("-----------------");
    }
}
