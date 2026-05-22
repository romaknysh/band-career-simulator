package bandsimulator.gui;

import bandsimulator.core.Gurt;
import bandsimulator.entity.Muzikant;
import bandsimulator.exception.NeplatnyMuzikantException;
import javax.swing.SwingUtilities;

/**
 * Vstupný bod programu.
 */
public final class Main {
    /**
     * Spustí simulátor kariéry hudobného gurtu.
     *
     * @param args argumenty príkazového riadku (nevyužívajú sa)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Gurt gurt = new Gurt("Radiohead ");
            try {
                gurt.pridajMuzikanta(new Muzikant("Thom Yorke", "vocals", 12));
                gurt.pridajMuzikanta(new Muzikant("Greenwood", "lead guitar", 8));
            } catch (NeplatnyMuzikantException e) {
                System.err.println(e.getMessage());
            }
            BandSimulatorGUI gui = new BandSimulatorGUI(gurt);
            gui.setVisible(true);
        });
    }
}