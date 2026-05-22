package bandsimulator.entity;

import bandsimulator.core.Gurt;
import java.util.List;

/**
 * Náhodná udalosť ktorá ovplyvní gurt.
 */
public class NahodnaUdalost implements SimulovatelnaEntita {
    private final TypUdalosti typ;
    private final int intenzita;
    private final String popis;
    private final Gurt gurt;

    /**
     * Vytvorí novú náhodnú udalosť.
     *
     * @param typ       typ udalosti
     * @param intenzita intenzita udalosti v rozsahu 1 až 10
     * @param popis     textový popis udalosti
     * @param gurt      gurt, ktorého sa udalosť týka
     */
    public NahodnaUdalost(TypUdalosti typ, int intenzita,
                          String popis, Gurt gurt) {
        this.typ = typ;
        this.intenzita = intenzita;
        this.popis = popis;
        this.gurt = gurt;
    }

    /**
     * Vykoná efekt udalosti na gurt podľa jej typu.
     *
     * @param tyzdne aktuálny týždeň simulácie
     */
    @Override
    public void simuluj(int tyzdne) {
        switch (this.typ) {
            case SKANDAL:
                this.gurt.pridajFanovanov(-(this.intenzita * 500));
                break;
            case OCENENIE:
                this.gurt.pridajFanovanov(this.intenzita * 1000);
                break;
            case VIRALNY_KLIC:
                this.gurt.pridajFanovanov(this.gurt.getFanovia());
                break;
            case ZRANENIE:
                this.zranNahodnehoMuzikanta();
                break;
            case ODCHOD_CLENA:
                this.odobrajNahodnehoMuzikanta();
                break;
            default:
                break;
        }
    }

    private void zranNahodnehoMuzikanta() {
        List<Muzikant> aktivni = this.gurt.getAktivniMuzikanti();
        if (aktivni.isEmpty()) {
            return;
        }
        int index = (int)(Math.random() * aktivni.size());
        Muzikant objet = aktivni.get(index);
        objet.zran();
        this.gurt.setPoslednaSprava(
            "Zranenie: " + objet.getMeno() + " vypadáva z nasledujúceho koncertu!");
    }

    private void odobrajNahodnehoMuzikanta() {
        List<Muzikant> aktivni = this.gurt.getAktivniMuzikanti();
        if (aktivni.size() <= 1) {
            return;
        }
        int index = (int)(Math.random() * aktivni.size());
        Muzikant odchadzajuci = aktivni.get(index);
        odchadzajuci.deaktivuj();
        this.gurt.setPoslednaSprava(
            "Odchod: " + odchadzajuci.getMeno() + " opustil gurt!");
    }

    /** @return textový popis udalosti */
    public String getPopis() {
        return this.popis;
    }

    /** @return typ udalosti */
    public TypUdalosti getTyp() {
        return this.typ;
    }

    /** @return intenzita udalosti */
    public int getIntenzita() {
        return this.intenzita;
    }
}
