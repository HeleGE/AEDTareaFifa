package Main;

import Menu.Menu;
import fifa.GestorPartidos;
import fifa.PartidoFIFA;
import fifa.PartidosFIFA;

import java.io.File;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        File archivo = new File("fifa.csv");

        List<PartidoFIFA> partidos = PartidosFIFA.completarListaPartidos(archivo);

        String[] opciones = {
                ". Listar todos los partidos",
                ". Añadir partido a favoritos",
                ". Filtrar partidos por país",
                ". Filtrar partidos ganados por un país",
                ". Filtrar partidos por año",
                ". Mostrar la mayor paliza"
        };

        Menu menu = new Menu(opciones,"MENU PARTIDOS DE FIFA");

        int opcion;
        do {
            opcion = menu.pedirOpcion(opciones.length);

            switch (opcion) {
                case 1:
                    System.out.println("LISTADO DE PARTIDOS:");
                    for (PartidoFIFA p : partidos) {
                        System.out.println(p.toStrings());
                    }
                    break;

                case 2:
                    System.out.print("Introduce el ID del partido a guardar en favoritos: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (id > 0 && id <= partidos.size()) {
                        PartidoFIFA elegido = partidos.get(id - 1);
                        GestorPartidos.aniadirFavoritos(elegido, new File("myFavourites.csv"));
                        System.out.println("Partido añadido a favoritos.");
                    } else {
                        System.out.println("ID no válido.");
                    }
                    break;

                case 3:
                    System.out.print("Introduce el país: ");
                    String pais = sc.nextLine();
                    GestorPartidos.filtrarPorPais(partidos,pais);
                    break;

                case 4:
                    System.out.print("Introduce el país/equipo: ");
                    String equipo = sc.nextLine();
                    GestorPartidos.filtrarGanadosPorPais(partidos, equipo);
                    break;

                case 5:
                    int anio=0;
                    do {
                        System.out.print("Introduce un año (1993 - 2022): ");
                        anio = sc.nextInt();
                        sc.nextLine();
                        if (anio < 1993 || anio > 2022) {
                            System.err.println("El año introducido se encuentra fuera del rango especificado.");
                        }
                    }while (anio < 1993 || anio > 2022);
                    GestorPartidos.filtrarPorAnio(partidos, anio);
                    break;

                case 6:
                    List<PartidoFIFA> palizas = GestorPartidos.mayorPaliza(partidos);
                    System.out.println("Partidos con mayor diferencia de goles:");
                    for (PartidoFIFA p : palizas) {
                        System.out.println(p.toStrings());
                    }
                    break;

                case 0:
                    System.out.println("FIN DEL PROGRAAMA.Chaitoo<3");
                break;
            }

        } while (opcion != 0);
    }
}
