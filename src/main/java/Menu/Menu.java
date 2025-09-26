package Menu;


import java.util.*;

public class Menu {

    private String[] texto;
    private String tituloMenu;

    public Menu(String[] texto, String tituloMenu) {
        this.texto = texto;
        this.tituloMenu = tituloMenu;
    }

    public void mostrarMenu() {
        mostrar(tituloMenu);
        for (int i = 0; i < texto.length; i++) {
            this.mostrar((i + 1) + texto[i]);
        }
    }

    public void mostrar(String textos) {
        System.out.println(textos);
    }


    public int pedirOpcion(int Max) {
        int numero;
        do {
            this.mostrarMenu();
            Scanner scanner = new Scanner(System.in);
            this.mostrar("0.Salir.\nIntroduzca la opcion que desea:");
            numero = scanner.nextInt();
            if ((numero > Max) || numero < 0) {
                mostrar("Error\n");
            }
        } while ((numero > Max) || numero < 0);
        return numero;
    }
}