package com.example;

public class Main {

    public static void main(String[] args) {

        Product laptop = new Product("P123", "Laptop", 1200.0, 50);
        Product mouse = new Product("P456", "Mouse Inalambrico", 25.5, 120);

        System.out.println("--- Datos iniciales ---");
        System.out.println(laptop);
        System.out.println(mouse);

        laptop.setStock(45);
        mouse.setPrice(22.0);

        System.out.println();
        System.out.println("--- Despues de actualizar ---");
        System.out.println("Nombre laptop: " + laptop.getName());
        System.out.println("Stock laptop: " + laptop.getStock());
        System.out.println("Nombre mouse: " + mouse.getName());
        System.out.println("Precio mouse: " + mouse.getPrice());
    }
}