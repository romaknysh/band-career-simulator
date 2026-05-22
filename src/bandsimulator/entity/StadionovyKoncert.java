package bandsimulator.entity;

import bandsimulator.core.Gurt;

/**
 * Štadiónový koncert — TV práva pridávajú fixný bonus 50 000 €.
 */
public class StadionovyKoncert extends Koncert {
    // má koncert TV prenos
    private final boolean maTv;

    /**
     * Vytvorí nový štadiónový koncert.
     *
     * @param maTv          true ak má koncert televízny prenos
     * @param tyzdneKonania týždeň, v ktorom sa koncert koná
     * @param gurt          gurt, ktorý koncert hrá
     */
    public StadionovyKoncert(boolean maTv, int tyzdneKonania, Gurt gurt) {
        super("Štadión", 50000, 80.0, tyzdneKonania, gurt);
        this.maTv = maTv;
    }

    /**
     * Vráti zisk z koncertu, pri TV prenose zvýšený o fixný bonus 50 000 €.
     *
     * @param navstevnost počet návštevníkov koncertu
     * @return celkový zisk v eurách
     */
    @Override
    public double getZisk(int navstevnost) {
        double zaklad = super.getZisk(navstevnost);
        if (this.maTv) {
            return zaklad + 50000;
        }
        return zaklad;
    }

    /** @return true ak má koncert televízny prenos */
    public boolean isMaTv() {
        return this.maTv;
    }
}
