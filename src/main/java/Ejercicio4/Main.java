package Ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static List<EventoUniversitario> listaEventos = new ArrayList<EventoUniversitario>();
    public static List<Estudiante> estudiantes = new ArrayList<Estudiante>();
    public static List<Inscripcion> inscripciones = new ArrayList<Inscripcion>();


    public static void main(String[] args) {

        //a
        Estudiante estudiante1 = new Estudiante("53145", "Laura");
        Estudiante estudiante2 = new Estudiante("54321", "Jorge");
        Estudiante estudiante3 = new Estudiante("54677", "Juan");

        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);
        estudiantes.add(estudiante3);


        //b
        System.out.println("Creando eventos...");
        EventoUniversitario evento1 = new EventoUniversitario("27", "Baile", 5000, false);
        listaEventos.add(evento1);

        //c
        Sala sala1 = new Sala(1,"Salon de Baile");

        evento1.asignarSala(sala1);

        //d
        Charla charla1 = new Charla(1, "Danza Contemporánea", 10, "Laura");
        Taller taller1 = new Taller(2, "Taller de Baile", 15, true);
        evento1.agregarActividad(charla1);
        evento1.agregarActividad(taller1);

        //e
        Inscripcion ins1 = charla1.inscribir(estudiante1);
        Inscripcion ins2 = charla1.inscribir(estudiante2);

        //f
        Inscripcion ins3 = taller1.inscribir(estudiante2);
        Inscripcion ins4 = taller1.inscribir(estudiante3);

        // Resumen
        evento1.mostrarDatos();













    }

}