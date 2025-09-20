package org.example;

// Main.java
public class Main {
    public static void main(String[] args) {
        Animal miPerro = new Perro("Max", 5, "Labrador");

        miPerro.mostrarInfo();
        miPerro.hacerSonido();
    }
}