package es.masanz.da.pj.dto;

import java.util.Objects;

public class Item {

    private int id;
    private String nombre;
    private int precio;

    public Item() {
        this(0,"SIN_NOMBRE",0);
    }

    public Item(int id, String nombre, int precio) {
        this.id = id;
        this.nombre = nombre;
    }

//    getters and setters


    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
//    fin de zona

//    si hay error , borrar y vuelve a insertar de nuevo...

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return id == item.id; // modificado
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // modificado
    }

    @Override
    public String toString() {
        return "Item{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }

}
