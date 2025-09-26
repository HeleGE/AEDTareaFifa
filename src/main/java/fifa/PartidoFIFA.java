package fifa;

public class PartidoFIFA {

    private int id;
    private final String fecha;
    private final String equipoLocal;
    private final String equipoVisitante;
    private final int golesLocal;
    private final int golesVisitante;
    private final String torneo;
    private final String ciudad;
    private final String pais;

    public PartidoFIFA(String fecha, String equipoLocal, String equipoVisitante, int golesLocal, int golesVisitante, String torneo, String ciudad, String pais, int id) {
        this.ciudad = ciudad;
        this.pais = pais;
        this.torneo = torneo;
        this.golesVisitante = golesVisitante;
        this.golesLocal = golesLocal;
        this.equipoVisitante = equipoVisitante;
        this.equipoLocal = equipoLocal;
        this.fecha = fecha;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public String getEquipoLocal() {
        return equipoLocal;
    }

    public String getEquipoVisitante() {
        return equipoVisitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public String getTorneo() {
        return torneo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getPais() {
        return pais;
    }

    public String toStrings () {
        return "Partido{" + "Identificador: " + id + ", fecha: " + fecha + ", equipoLocal: " + equipoLocal +
                ", equipoVisitante: " + equipoVisitante + ", golesLocal: " + golesLocal + ", golesVisitante: " +
                golesVisitante + ", torneo: " + torneo + ", ciudad: " + ciudad + ", pais: " + pais + '}';
    }
    public String toCSV () {
        return id + "," + fecha + "," + equipoLocal +
                "," + equipoVisitante + "," + golesLocal + "," +
                golesVisitante + "," + torneo + "," + ciudad + "," + pais;
    }
}