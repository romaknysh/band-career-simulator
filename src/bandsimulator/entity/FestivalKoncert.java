package bandsimulator.entity;

import bandsimulator.core.Gurt;

/**
 * Festivalový koncert — sponzori pridávajú bonus 20% k zisku.
 */
public class FestivalKoncert extends Koncert {
    private final String headliner;

    /**
     * Vytvorí nový festivalový koncert.
     *
     * @param headliner    názov hlavnej hviezdy festivalu
     * @param tyzdneKonania týždeň, v ktorom sa koncert koná
     * @param gurt         gurt, ktorý koncert hrá
     */
    public FestivalKoncert(String headliner, int tyzdneKonania, Gurt gurt) {
        super("Festival", 5000, 40.0, tyzdneKonania, gurt);
        this.headliner = headliner;
    }

    /**
     * Vráti zisk z koncertu zvýšený o 20 % vďaka sponzorom.
     *
     * @param navstevnost počet návštevníkov koncertu
     * @return zisk po aplikovaní festivalového bonusu
     */
    @Override
    public double getZisk(int navstevnost) {
        return super.getZisk(navstevnost) * 1.2;
    }

    /** @return názov hlavnej hviezdy festivalu */
    public String getHeadliner() {
        return this.headliner;
    }
}
