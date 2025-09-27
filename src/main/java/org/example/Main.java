package org.example;

import org.example.biblioteca.Libro;
import org.example.biblioteca.MaterialBiblioteca;
import org.example.biblioteca.Revista;
import org.example.biblioteca.Tesis;

public class Main {
    public static void main(String[] args) {
        // Crear un arreglo de MaterialBiblioteca
        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        // Crear instancias de cada tipo de material
        materiales[0] = new Libro("Don Quijote", "Miguel de Cervantes", 1605, "Novela");
        materiales[1] = new Revista("National Geographic", "National Geographic Society", 2023, 256);
        materiales[2] = new Tesis("Inteligencia Artificial en la Educación", "Juan Pérez", 2023, "Universidad Autónoma");

        // Recorrer el arreglo y mostrar la información de cada material
        System.out.println("Materiales en la Biblioteca:");
        System.out.println("=========================");

        for (MaterialBiblioteca material : materiales) {
            material.mostrarInfo();
        }
    }
}
