package es.masanz.da.pj.dto;

import java.util.Objects;

public class Usuario {

    private int id;
    private String nombre;

    public Usuario() {
        this(0,"SIN_NOMBRE");
    }

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

//    getters and setters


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


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return id == usuario.id ; // he quitado algo aqui, pero si no lo tocas no pasa nada
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }

}
