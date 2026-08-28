package Ejercicio2;


import java.util.ArrayList;
import java.util.List;

public class EventoUniversitario {
    public String id;
    public String titulo;
    public double costoBase;
    public boolean gratuito;
    private static int cantidadEventos;
    private List<Sala> salas = new ArrayList<Sala>();
    private List<Actividad> actividades = new ArrayList<Actividad>();
    private Sala sala;


    static {
        cantidadEventos = 0;
    }

    public EventoUniversitario() {
        cantidadEventos++;
    }

    public EventoUniversitario(String id, String titulo, double costoBase, boolean gratuito) {
        this.id = id;
        this.titulo = titulo;
        this.costoBase = costoBase;
        this.gratuito = gratuito;
        cantidadEventos++;
    }

    public EventoUniversitario(EventoUniversitario otro) {
        this.id = otro.id;
        this.titulo = otro.titulo;
        this.costoBase = otro.costoBase;
        this.gratuito = otro.gratuito;
        cantidadEventos++;
    }

    public double calcularCostoEstimado() {

        return 0;
    }

    public void asignarSala(Sala sala) {
        this.salas.add(sala);
    }

    public void crearActividad(int id, String titulo, int cupo) {
        Actividad actividad = new Actividad(id, titulo, cupo);
        this.actividades.add(actividad);
    }

    public static int getCantidadEventos() {
        return cantidadEventos;
    }

    public List<Actividad> getActividades() {
        return actividades;
    }

    @Override
    public String toString() {
        return "EventoUniversitario{" +
                "id='" + id + '\'' +
                ", titulo='" + titulo + '\'' +
                ", costoBase=" + costoBase +
                ", gratuito=" + gratuito +
                '}';
    }

    public void mostrarDatos() {
        System.out.println(this.toString());
        System.out.println(this.salas);
        System.out.println(this.actividades);
        System.out.println();
    }
}



