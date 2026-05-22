package bandsimulator.entity;

import bandsimulator.core.Gurt;
import bandsimulator.core.KariernaFaza;

/**
 * Koncert — základná trieda pre všetky typy koncertov.
 */
public class Koncert implements SimulovatelnaEntita {
    private final String nazovMiesta;
    private final int kapacita;
    private final double cenaListka;
    private final int tyzdneKonania;
    private boolean bol;
    private final Gurt gurt;

    /**
     * Vytvorí nový koncert so zadanými parametrami.
     *
     * @param nazovMiesta   názov miesta konania koncertu
     * @param kapacita      maximálny počet návštevníkov
     * @param cenaListka    cena jedného lístka v eurách
     * @param tyzdneKonania týždeň, v ktorom sa koncert koná
     * @param gurt          gurt, ktorý koncert hrá
     */
    public Koncert(String nazovMiesta, int kapacita,
                   double cenaListka, int tyzdneKonania, Gurt gurt) {
        this.nazovMiesta = nazovMiesta;
        this.kapacita = kapacita;
        this.cenaListka = cenaListka;
        this.tyzdneKonania = tyzdneKonania;
        this.bol = false;
        this.gurt = gurt;
    }

    /**
     * Simuluje koncert v zadanom týždni.
     * Ak už koncert prebehol alebo ešte nenastal jeho týždeň, nič nevykoná.
     *
     * @param tyzdne aktuálny týždeň simulácie
     */
    @Override
    public void simuluj(int tyzdne) {
        if (this.bol || tyzdne != this.tyzdneKonania) {
            return;
        }
        this.bol = true;
        int navstevnost = this.vypocitajNavstevnost();
        double zisk = this.getZisk(navstevnost);
        int noviiFanovia = navstevnost / 10;
        this.gurt.pridajPeniaze(zisk);
        this.gurt.pridajFanovanov(noviiFanovia);
        this.gurt.setPoslednaSprava(
            "Koncert v " + this.nazovMiesta
            + ": " + navstevnost + " návštevníkov, zisk "
            + String.format("%.0f", zisk) + " €, +"
            + noviiFanovia + " fanúšikov");
    }

    /**
     * Vypočíta očakávanú návštevnosť koncertu na základe skillu,
     * pripravenosti muzikantov, počtu fanúšikov a kariérnej fázy gurtu.
     *
     * @return počet návštevníkov, maximálne kapacita miesta
     */
    public int vypocitajNavstevnost() {
        double priemernySkill = this.gurt.getPriemernySkill();
        int pocetPripravenych = this.gurt.getPocetPripravenych();
        int vsetciMuzikanti = this.gurt.getPocetMuzikantov();
        int fanovia = this.gurt.getFanovia();

        if (pocetPripravenych == 0 || vsetciMuzikanti == 0) {
            return 0;
        }

        double zaklad = fanovia * 0.1;
        double skillModifikator = 0.5 + (priemernySkill / 100.0);
        double pripravenostModifikator =
            (double)pocetPripravenych / vsetciMuzikanti;
        double fazaModifikator = this.getFazaModifikator();

        int navstevnost = (int)(zaklad * skillModifikator
            * pripravenostModifikator * fazaModifikator);
        return Math.min(navstevnost, this.kapacita);
    }

    private double getFazaModifikator() {
        KariernaFaza faza = this.gurt.getFaza();
        switch (faza) {
            case GARAZ:
                return 0.5;
            case LOCAL:
                return 0.8;
            case INDIE:
                return 1.0;
            case SIGNED:
                return 1.5;
            case STADIUM:
                return 2.0;
            default:
                return 1.0;
        }
    }

    /**
     * Vypočíta zisk z koncertu na základe návštevnosti.
     *
     * @param navstevnost počet návštevníkov koncertu
     * @return zisk v eurách
     */
    public double getZisk(int navstevnost) {
        return navstevnost * this.cenaListka;
    }

    /** @return názov miesta konania koncertu */
    public String getNazovMiesta() {
        return this.nazovMiesta;
    }

    /** @return maximálna kapacita miesta */
    public int getKapacita() {
        return this.kapacita;
    }

    /** @return cena jedného lístka v eurách */
    public double getCenaListka() {
        return this.cenaListka;
    }

    /** @return týždeň, v ktorom sa koncert koná */
    public int getTyzdneKonania() {
        return this.tyzdneKonania;
    }
}
