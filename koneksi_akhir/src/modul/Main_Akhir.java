package modul;

import javax.swing.SwingUtilities;
import modul.FromLaundry_Akhir;

public class Main_Akhir {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FromLaundry_Akhir().setVisible(true);
            }
        });
    }
}