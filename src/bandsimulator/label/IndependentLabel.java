package bandsimulator.label;

import bandsimulator.core.Gurt;
import bandsimulator.entity.SimulovatelnaEntita;

/**
 * Nezávislý label — nižšie royalty, plná kreativita
 */
public class IndependentLabel implements SimulovatelnaEntita, Zmluva {
    private final double podiel;
    private final int maxArtistov;
    private Gurt gurt;

    /**
     * Vytvorí nový nezávislý label so zadanými parametrami.
     *
     * @param podiel       podiel royalty strhávaný z príjmov gurtu (0.0 až 1.0)
     * @param maxArtistov  maximálny počet umelcov pod labelom
     */
    public IndependentLabel(double podiel, int maxArtistov) {
        this.podiel = podiel;
        this.maxArtistov = maxArtistov;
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
        double strhnute = this.gurt.getPeniaze() * this.podiel;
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
        return this.podiel;
    }

    /** @return názov labelu s maximálnym počtom umelcov */
    @Override
    public String getNazovLabelu() {
        return "Independent (max " + this.maxArtistov + " artistov)";
    }

    /** @return maximálny počet umelcov pod labelom */
    public int getMaxArtistov() {
        return this.maxArtistov;
    }
}
