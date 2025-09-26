package fifa;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PartidosFIFA {

    public static List<PartidoFIFA> completarListaPartidos(File archivo) {
        List<PartidoFIFA> listaPartidos = new ArrayList<>();
        int id = 1;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine();
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                PartidoFIFA partido = new PartidoFIFA(datos[0], datos[1], datos[2], Integer.parseInt(datos[9]), Integer.parseInt(datos[10]), datos[11], datos[12], datos[13], id);
                //(fecha, equipoLocal, equipoVisitante, golesLocal, golesVisitante, torneo, ciudad, pais, id);
                listaPartidos.add(partido);
                id++;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return listaPartidos;

    }
}
