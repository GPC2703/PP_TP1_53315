package Ejercicio2;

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

        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);


        //b
        System.out.println("Creando eventos...");
        EventoUniversitario evento1 = new EventoUniversitario("Laura", "Baile", 5000, false);
        EventoUniversitario evento2 = new EventoUniversitario("Jorge", "Fiesta", 3000, false);

        listaEventos.add(evento1);
        listaEventos.add(evento2);

        //c
        Sala sala1 = new Sala(1,"Salon de Baile");
        Sala sala2 = new Sala(1, "Salon de Eventos multiples");

        evento1.asignarSala(sala1);
        evento2.asignarSala(sala2);

        //d
        evento1.crearActividad(1, "Danza", 10);
        evento2.crearActividad(2, "Baile", 15);

        //e
        for (EventoUniversitario ev: listaEventos){
            for (Actividad act: ev.getActividades()){
                for (Estudiante est : estudiantes){
                    Inscripcion ins = act.inscribir(est);
                }
            }
        }

        //f
        evento1.mostrarDatos();
        evento2.mostrarDatos();


        //g
        System.out.println("Cantidad de eventos creados: " + EventoUniversitario.getCantidadEventos());













    }

}