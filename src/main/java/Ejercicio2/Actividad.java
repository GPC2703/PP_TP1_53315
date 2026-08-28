package Ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Actividad {
    private int id;
    private String titulo;
    private int cupoMaximo;
    public final static int CUPO_MINIMO = 5;
    List<Inscripcion> inscripciones = new ArrayList<Inscripcion>();

    public Actividad(int id, String titulo, int cupoMaximo) {
        this.id = id;
        this.titulo = titulo;
        this.cupoMaximo = cupoMaximo;
    }

    public Inscripcion inscribir(Estudiante estudiante){
        Inscripcion nuevaInscripcion = new Inscripcion(estudiante, "Confirmado");
        this.inscripciones.add(nuevaInscripcion);
        return nuevaInscripcion;
    }

    public void mostrarInscripciones() {
        for (Inscripcion ins : this.inscripciones) {
            System.out.println(ins); // Llama implícitamente a ins.toString()
        }
    }


    @Override
    public String toString() {
        return "Actividad{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", cupoMaximo=" + cupoMaximo +
                ", inscripciones=" + inscripciones +
                '}';
    }
}
