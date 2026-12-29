package app;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            InventarioGUI janela = new InventarioGUI();

            janela.setVisible(true);

        });
    }
}