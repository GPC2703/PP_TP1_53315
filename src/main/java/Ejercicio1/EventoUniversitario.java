package Ejercicio1;

public class EventoUniversitario {
    public String id;
    public String titulo;
    public double costoBase;
    public boolean gratuito;
    private static int cantidadEventos;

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

    public EventoUniversitario (EventoUniversitario otro) {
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

    }

    public void crearActividad(int id, String titulo, int cupo) {

    }

    public static int getCantidadEventos() {
        return cantidadEventos;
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
    }
}



