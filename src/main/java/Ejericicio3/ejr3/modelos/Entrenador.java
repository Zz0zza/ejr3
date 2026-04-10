package Ejericicio3.ejr3.modelos;

import Ejericicio3.ejr3.Categoria;
import Ejericicio3.ejr3.Equipo;
import java.util.Deque;
import java.util.ArrayDeque;

public class Entrenador {
    private String nombre;
    private Categoria categoria;
    private Equipo equipo;
    private Deque<Jugador> jugadores;
    private int partidosGanados;

    public Entrenador() {
        this.jugadores = new ArrayDeque<>();
    }

    public Entrenador(String nombre, Categoria categoria, Equipo equipo, int partidosGanados) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.partidosGanados = partidosGanados;
        this.jugadores = new ArrayDeque<>();
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }
    public void setPartidosGanados(int partidosGanados) { this.partidosGanados = partidosGanados; }

    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Equipo getEquipo() { return equipo; }
    public Deque<Jugador> getJugadores() { return jugadores; }
    public int getPartidosGanados() { return partidosGanados; }
}
