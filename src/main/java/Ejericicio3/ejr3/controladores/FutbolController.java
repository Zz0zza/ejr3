package Ejericicio3.ejr3.controladores;

import Ejericicio3.ejr3.Categoria;
import Ejericicio3.ejr3.Equipo;
import Ejericicio3.ejr3.modelos.Jugador;
import Ejericicio3.ejr3.modelos.Entrenador;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class FutbolController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/punto1";
    }

    // ===================== PUNTO 1 =====================
    // Crear 5 jugadores ENVIGADO-JUNIOR con goles en Stack
    // Crear Stack<Jugador>, crear Entrenador con ese Deque
    @GetMapping("/punto1")
    public String punto1(Model model) {
        Jugador j1 = new Jugador("Carlos Perez", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j2 = new Jugador("Andres Lopez", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j3 = new Jugador("Miguel Torres", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j4 = new Jugador("David Ramirez", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j5 = new Jugador("Juan Gomez", Categoria.JUNIOR, Equipo.ENVIGADO);

        j1.agregarGol(2); j1.agregarGol(1); j1.agregarGol(0); j1.agregarGol(3); j1.agregarGol(1);
        j2.agregarGol(0); j2.agregarGol(2); j2.agregarGol(1); j2.agregarGol(0); j2.agregarGol(2);
        j3.agregarGol(1); j3.agregarGol(1); j3.agregarGol(1); j3.agregarGol(2); j3.agregarGol(0);
        j4.agregarGol(3); j4.agregarGol(0); j4.agregarGol(2); j4.agregarGol(1); j4.agregarGol(1);
        j5.agregarGol(0); j5.agregarGol(0); j5.agregarGol(1); j5.agregarGol(0); j5.agregarGol(2);

        Stack<Jugador> jugadores = new Stack<>();
        jugadores.push(j1);
        jugadores.push(j2);
        jugadores.push(j3);
        jugadores.push(j4);
        jugadores.push(j5);

        Entrenador entrenador = new Entrenador("Profesor Garcia", Categoria.JUNIOR, Equipo.ENVIGADO, 10);
        for (Jugador j : jugadores) {
            entrenador.getJugadores().add(j);
        }

        model.addAttribute("jugadores", jugadores);
        model.addAttribute("entrenador", entrenador);
        return "punto1";
    }

    // ===================== PUNTO 2 =====================
    // ListIterator sobre Stack<Jugador>
    // Iterator sobre Deque del entrenador
    @GetMapping("/punto2")
    public String punto2(Model model) {
        Stack<Jugador> jugadores = new Stack<>();
        crearJugadoresBasicos(jugadores);

        Entrenador entrenador = new Entrenador("Profesor Garcia", Categoria.JUNIOR, Equipo.ENVIGADO, 10);
        for (Jugador j : jugadores) {
            entrenador.getJugadores().add(j);
        }

        // ListIterator del Stack
        List<Jugador> listaDesdeListIterator = new ArrayList<>();
        ListIterator<Jugador> listIterator = jugadores.listIterator();
        while (listIterator.hasNext()) {
            listaDesdeListIterator.add(listIterator.next());
        }

        // Iterator del Deque del entrenador
        List<Jugador> listaDesdeIterator = new ArrayList<>();
        Iterator<Jugador> iterator = entrenador.getJugadores().iterator();
        while (iterator.hasNext()) {
            listaDesdeIterator.add(iterator.next());
        }

        model.addAttribute("listaIterator", listaDesdeListIterator);
        model.addAttribute("listaDeque", listaDesdeIterator);
        return "punto2";
    }

    // ===================== PUNTO 3 =====================
    // Convertir Stack a Deque, filtrar NACIONAL con streams
    @GetMapping("/punto3")
    public String punto3(Model model) {
        Stack<Jugador> jugadores = new Stack<>();
        crearJugadoresBasicos(jugadores);

        // Agregar jugadores de NACIONAL para demostrar el filtro
        jugadores.push(new Jugador("Luis Martinez", Categoria.PROFESIONAL, Equipo.NACIONAL));
        jugadores.push(new Jugador("Pedro Sanchez", Categoria.SEMIPROFESIONAL, Equipo.NACIONAL));

        // Conversión indicada en el enunciado
        Deque<Jugador> dequeJugadores = new ArrayDeque<>(jugadores);

        // Programación funcional: filtrar NACIONAL e imprimir nombres
        List<String> nombresNacional = dequeJugadores.stream()
            .filter(j -> j.getEquipo() == Equipo.NACIONAL)
            .map(Jugador::getNombre)
            .collect(Collectors.toList());

        model.addAttribute("nombresNacional", nombresNacional);
        model.addAttribute("todosJugadores", new ArrayList<>(dequeJugadores));
        return "punto3";
    }

    // ===================== PUNTO 4 =====================
    // Function<Jugador, Integer> que suma todos los goles del jugador
    @GetMapping("/punto4")
    public String punto4(Model model) {
        Stack<Jugador> jugadores = new Stack<>();
        crearJugadoresBasicos(jugadores);

        // Definir la Function<T,R>
        Function<Jugador, Integer> sumarGoles = jugador -> {
            int suma = 0;
            for (int gol : jugador.getGoles()) {
                suma += gol;
            }
            return suma;
        };

        // Aplicar la función a cada jugador
        List<Map<String, Object>> resultados = new ArrayList<>();
        for (Jugador j : jugadores) {
            Map<String, Object> dato = new HashMap<>();
            dato.put("nombre", j.getNombre());
            dato.put("equipo", j.getEquipo());
            dato.put("goles", j.getGoles());
            dato.put("total", sumarGoles.apply(j));  // apply() pone a funcionar la Function
            resultados.add(dato);
        }

        model.addAttribute("resultados", resultados);
        return "punto4";
    }

    // ===================== PUNTO 5 =====================
    // Método verTotalGoles en Jugador recibe la Function del punto 4
    @GetMapping("/punto5")
    public String punto5(Model model) {
        Stack<Jugador> jugadores = new Stack<>();
        crearJugadoresBasicos(jugadores);

        // La misma Function del punto 4
        Function<Jugador, Integer> sumarGoles = jugador -> {
            int suma = 0;
            for (int gol : jugador.getGoles()) {
                suma += gol;
            }
            return suma;
        };

        // Cada jugador llama verTotalGoles() pasándole la función
        List<Map<String, Object>> resultados = new ArrayList<>();
        for (Jugador j : jugadores) {
            j.verTotalGoles(sumarGoles); // imprime en consola
            Map<String, Object> dato = new HashMap<>();
            dato.put("nombre", j.getNombre());
            dato.put("goles", j.getGoles());
            dato.put("total", sumarGoles.apply(j));
            resultados.add(dato);
        }

        model.addAttribute("resultados", resultados);
        return "punto5";
    }

    // ===================== MÉTODO AUXILIAR =====================
    private void crearJugadoresBasicos(Stack<Jugador> jugadores) {
        Jugador j1 = new Jugador("Carlos Perez", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j2 = new Jugador("Andres Lopez", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j3 = new Jugador("Miguel Torres", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j4 = new Jugador("David Ramirez", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j5 = new Jugador("Juan Gomez", Categoria.JUNIOR, Equipo.ENVIGADO);

        j1.agregarGol(2); j1.agregarGol(1); j1.agregarGol(0); j1.agregarGol(3); j1.agregarGol(1);
        j2.agregarGol(0); j2.agregarGol(2); j2.agregarGol(1); j2.agregarGol(0); j2.agregarGol(2);
        j3.agregarGol(1); j3.agregarGol(1); j3.agregarGol(1); j3.agregarGol(2); j3.agregarGol(0);
        j4.agregarGol(3); j4.agregarGol(0); j4.agregarGol(2); j4.agregarGol(1); j4.agregarGol(1);
        j5.agregarGol(0); j5.agregarGol(0); j5.agregarGol(1); j5.agregarGol(0); j5.agregarGol(2);

        jugadores.push(j1);
        jugadores.push(j2);
        jugadores.push(j3);
        jugadores.push(j4);
        jugadores.push(j5);
    }
}
