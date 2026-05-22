package bandsimulator.entity;

import bandsimulator.core.Gurt;

/**
 * Garážový koncert — malé miesto, nízka cena lístka.
 */
public class GarazovyKoncert extends Koncert {
    /**
     * Vytvorí nový garážový koncert.
     *
     * @param tyzdneKonania týždeň, v ktorom sa koncert koná
     * @param gurt          gurt, ktorý koncert hrá
     */
    public GarazovyKoncert(int tyzdneKonania, Gurt gurt) {
        super("Garáž", 50, 5.0, tyzdneKonania, gurt);
    }
}
