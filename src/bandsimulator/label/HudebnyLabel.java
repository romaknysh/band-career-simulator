package bandsimulator.label;

import bandsimulator.core.Gurt;
import bandsimulator.entity.SimulovatelnaEntita;

/**
 * Veľký hudobný label — vysoké royalty, tlačí na gurt každý týždeň.
 */
public class HudebnyLabel implements SimulovatelnaEntita, Zmluva {
    private final String nazov;
    private final double royaltyRate;
    private final boolean jeVelky;
    private Gurt gurt;

    /**
     * Vytvorí nový hudobný label so zadanými parametrami.
     *
     * @param nazov       názov labelu
     * @param royaltyRate podiel royalty strhávaný z príjmov gurtu (0.0 až 1.0)
     * @param jeVelky     true ak ide o veľký label
     */
    public HudebnyLabel(String nazov, double royaltyRate, boolean jeVelky) {
        this.nazov = nazov;
        this.royaltyRate = royaltyRate;
        this.jeVelky = jeVelky;
        this.gurt = null;
    }

    /**
     * Strhne royalty z financií gurtu.
     *
     * @param tyzdne aktuálny týždeň simulácie
     */
    @Override
    public void simuluj(int tyzdne) {
        if (this.gurt == null) {
            return;
        }
        double strhnute = this.gurt.getPeniaze() * this.royaltyRate;
        this.gurt.pridajPeniaze(-strhnute);
    }

    /**
     * Podpíše zmluvu s gurtom a zaregistruje label ako simulovateľnú entitu.
     *
     * @param gurtParam gurt, s ktorým sa zmluva podpisuje
     */
    @Override
    public void podpis(Gurt gurtParam) {
        this.gurt = gurtParam;
        gurtParam.pridajEntitu(this);
    }

    /** @return podiel royalty strhávaný z príjmov gurtu */
    @Override
    public double getRoyaltyRate() {
        return this.royaltyRate;
    }

    /** @return názov labelu */
    @Override
    public String getNazovLabelu() {
        return this.nazov;
    }

    /** @return true ak ide o veľký label */
    public boolean isJeVelky() {
        return this.jeVelky;
    }
}
