package Ejericicio3.ejr3.modelos;

import Ejericicio3.ejr3.Categoria;
import Ejericicio3.ejr3.Equipo;
import java.util.Stack;
import java.util.function.Function;

public class Jugador {
    private String nombre;
    private Categoria categoria;
    private Equipo equipo;
    private Stack<Integer> goles;

    public Jugador() {
        this.goles = new Stack<>();
    }

    public Jugador(String nombre, Categoria categoria, Equipo equipo) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.goles = new Stack<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Stack<Integer> getGoles() {
        return goles;
    }

    public void agregarGol(int gol) {
        goles.push(gol);
    }

    public void verTotalGoles(Function<Jugador, Integer> funcion) {
        Integer total = funcion.apply(this);
        System.out.println("Total goles de " + nombre + ": " + total);
    }
}
