package Ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static List<EventoUniversitario> listaEventos = new ArrayList<EventoUniversitario>();


    public static void main(String[] args) {
        //a
        System.out.println("Creando eventos...");
        Ejercicio1.EventoUniversitario evento1 = new Ejercicio1.EventoUniversitario("Gabo", "Cumpleaños", 5000, false);
        Ejercicio1.EventoUniversitario evento2 = new Ejercicio1.EventoUniversitario("Jorge", "Fiesta", 3000, false);

        //b
        System.out.println("Creando copias de los eventos...");
        Ejercicio1.EventoUniversitario copia1 = new Ejercicio1.EventoUniversitario(evento1);
        Ejercicio1.EventoUniversitario copia2 = new Ejercicio1.EventoUniversitario(evento2);

        //c
        evento1.mostrarDatos();
        evento2.mostrarDatos();
        copia1.mostrarDatos();
        copia2.mostrarDatos();

        //d
        System.out.println("Cantidad de eventos creados: " + EventoUniversitario.getCantidadEventos());













    }

}