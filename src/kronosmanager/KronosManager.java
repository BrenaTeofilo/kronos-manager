package kronosmanager;

import br.com.kronos.view.MainFrame;
import javax.swing.SwingUtilities;

public class KronosManager {

    public static void main(String[] args) {
        System.out.println("=== KRONOS MANAGER - SISTEMA INICIALIZADO ===\n");

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
