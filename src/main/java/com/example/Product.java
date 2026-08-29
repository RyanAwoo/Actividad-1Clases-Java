package com.example;

public class Product {

    private String id;
    private String nombre;
    private double precio;
    private int stock;

    public Product(String id, String nombre, double precio, int stock){
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }

    public String getName(){
        return nombre;
    }
    public void setName(String nombre){
        this.nombre = nombre;
    }

    public double getPrice(){
        return precio;
    }
    public void setPrice(double precio){
        if(precio < 0){
            System.out.println("el precio no puede ser negativo, se deja el que tenia");
            return;
        }
        this.precio = precio;
    }

    public int getStock(){
        return stock;
    }
    public void setStock(int stock){
        if(stock < 0){
            System.out.println("el stock no puede quedar negativo");
            return;
        }
        this.stock = stock;
    }

    public String toString(){
        return "Producto [ID: " + id + ", Nombre: " + nombre + ", Precio: " + precio + ", Stock: " + stock + "]";
    }
}