package fifa;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GestorPartidos {
    public static void aniadirFavoritos(PartidoFIFA partido, File ficheroFavs) {
        try (FileWriter fw = new FileWriter(ficheroFavs, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(partido.toStrings());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static String formatearPalabra(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            return palabra;
        }

        palabra = palabra.trim().toLowerCase();

        return palabra.substring(0, 1).toUpperCase() + palabra.substring(1);
    }

    public static void guardarEnFichero(List<PartidoFIFA> lista, File salida) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(salida))) {
            for (PartidoFIFA p : lista) {
                bw.write(p.toCSV());
                bw.newLine();
            }
            System.out.println("Archivo creado: " + salida.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<PartidoFIFA> filtrarPorPais(List<PartidoFIFA> lista, String pais) {
        List<PartidoFIFA> filtrados = new ArrayList<>();
        for (PartidoFIFA p : lista) {
            if (p.getPais().equalsIgnoreCase(pais)) {
                filtrados.add(p);
            }
        }

        if (filtrados.isEmpty()) {
            System.out.println("No se encontraron partidos en " + pais);
            return filtrados;
        }

        System.out.println("Partidos en " + formatearPalabra(pais) + ":");
        for (PartidoFIFA p : filtrados) {
            System.out.println(p.toStrings());
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("¿Deseas guardar estos partidos en un fichero? (si/no): ");
        String respuesta = sc.nextLine();

        if (respuesta.equalsIgnoreCase("si")) {
            guardarEnFichero(filtrados, new File(formatearPalabra(pais) + ".csv"));
        }

        return filtrados;
    }


    public static void filtrarGanadosPorPais(List<PartidoFIFA> lista, String equipo) {
        List<PartidoFIFA> filtrados = new ArrayList<>();
        for (PartidoFIFA p : lista) {
            if ((p.getEquipoLocal().equalsIgnoreCase(equipo) && p.getGolesLocal() > p.getGolesVisitante()) || (p.getEquipoVisitante().equalsIgnoreCase(equipo) && p.getGolesVisitante() > p.getGolesLocal())) {
                filtrados.add(p);
            }
        }

        if (filtrados.isEmpty()) {
            System.out.println("No se encontraron partidos en " + formatearPalabra(equipo));

        }

        System.out.println("Partidos ganados por " + formatearPalabra(equipo) + ":");
        for (PartidoFIFA p : filtrados) {
            System.out.println(p.toStrings());
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("¿Deseas guardar estos partidos en un fichero? (si/no): ");
        String respuesta = sc.nextLine();

        if (respuesta.equalsIgnoreCase("si")) {
            guardarEnFichero(filtrados, new File("wonBy"+formatearPalabra(equipo) + ".csv"));
        }
    }


    public static void filtrarPorAnio(List<PartidoFIFA> lista, int anio) {
        List<PartidoFIFA> filtrados = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");


            try {
                for (PartidoFIFA p : lista) {
                LocalDate fecha = LocalDate.parse(p.getFecha(), formatter);
                if (fecha.getYear() == anio) {
                    filtrados.add(p);
                } }
            } catch (Exception e) {
                System.out.println("Error al parsear fecha: ");
            }


        if (filtrados.isEmpty()) {
            System.out.println("No se encontraron partidos en el año " + anio);
        }

        System.out.println("Partidos del año " + anio + ":");
        for (PartidoFIFA p : filtrados) {
            System.out.println(p.toStrings());
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("¿Deseas guardar estos partidos en un fichero? (si/no): ");
        String respuesta = sc.nextLine();

        if (respuesta.equalsIgnoreCase("si")) {
            guardarEnFichero(filtrados, new File("gamesOf" + anio + ".csv"));
        }
    }




    public static List<PartidoFIFA> mayorPaliza(List<PartidoFIFA> lista) {
        int maxDiff = 0;
        for (PartidoFIFA p : lista) {
            int diff = Math.abs(p.getGolesLocal() - p.getGolesVisitante());
            if (diff > maxDiff) {
                maxDiff = diff;
            }
        }
        List<PartidoFIFA> resultado = new ArrayList<>();
        for (PartidoFIFA p : lista) {
            int diff = Math.abs(p.getGolesLocal() - p.getGolesVisitante());
            if (diff == maxDiff) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}

