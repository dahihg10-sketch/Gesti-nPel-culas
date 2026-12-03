import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TablaHash tabla = new TablaHash();

            Interfaz ventana = new Interfaz(tabla);

            ventana.setVisible(true);
        });
    }
}