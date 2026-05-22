package bandsimulator.label;

import bandsimulator.core.Gurt;

/**
 * Rozhranie pre zmluvy s hudobnými labelmi
 */
public interface Zmluva {
    /**
     * Podpíše zmluvu s gurtom.
     *
     * @param gurt gurt, s ktorým sa zmluva podpisuje
     */
    void podpis(Gurt gurt);

    /**
     * Vráti podiel royalty strhávaný z príjmov gurtu.
     *
     * @return podiel royalty (0.0 až 1.0)
     */
    double getRoyaltyRate();

    /**
     * Vráti názov labelu.
     *
     * @return názov labelu
     */
    String getNazovLabelu();
}
