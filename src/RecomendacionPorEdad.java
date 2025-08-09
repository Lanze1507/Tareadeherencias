import java.util.ArrayList;
import java.util.List;

public class RecomendacionPorEdad {
    private int edadUsuario;
    private List<String> listaGeneros;
    private List<String> listaTop10;
    private List<String> listaPorEdad;

    public RecomendacionPorEdad(int edad) {
        this.edadUsuario = edad;
        this.listaGeneros = new ArrayList<>();
        this.listaTop10 = new ArrayList<>();
        this.listaPorEdad = new ArrayList<>();
        inicializarListas();
    }

    // Metodo que carga t0do al momento de crear el objeto
    private void inicializarListas() {
        cargarGeneros();
        cargarTop10DelDia();
        cargarSegunEdad();
    }

    // Segun la edad
    private void cargarSegunEdad() {
        if (edadUsuario < 12) {
            listaPorEdad.add("Intensamente 2");
            listaPorEdad.add("Minions");
            listaPorEdad.add("Kung Fu Panda");
        } else if (edadUsuario <= 17) {
            listaPorEdad.add("Spider-Man: No Way Home");
            listaPorEdad.add("Guardianes de la Galaxia");
            listaPorEdad.add("Avengers: Endgame");
        } else {
            listaPorEdad.add("El Padrino");
            listaPorEdad.add("Inception");
            listaPorEdad.add("Oppenheimer");
        }
    }

    // Generos
    private void cargarGeneros() {
        listaGeneros.add("Acción");
        listaGeneros.add("Comedia");
        listaGeneros.add("Drama");
        listaGeneros.add("Fantasía");
        listaGeneros.add("Ciencia Ficción");
        listaGeneros.add("Animación");
    }

    // peliculas mas vistas
    private void cargarTop10DelDia() {
        listaTop10.add("Oppenheimer");
        listaTop10.add("Barbie");
        listaTop10.add("El Rey León");
        listaTop10.add("Shrek");
        listaTop10.add("Avatar: El Camino del Agua");
        listaTop10.add("Coco");
        listaTop10.add("Frozen 2");
        listaTop10.add("Avengers: Endgame");
        listaTop10.add("Jurassic World");
        listaTop10.add("Inception");
    }

    public List<String> obtenerGeneros() {
        return listaGeneros;
    }

    public List<String> obtenerTop10() {
        return listaTop10;
    }

    public List<String> obtenerPorEdad() {
        return listaPorEdad;
    }
}
