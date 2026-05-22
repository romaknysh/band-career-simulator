package bandsimulator.core;

import bandsimulator.entity.Koncert;
import bandsimulator.entity.Muzikant;
import bandsimulator.entity.NahodnaUdalost;
import bandsimulator.entity.SimulovatelnaEntita;
import bandsimulator.entity.TypUdalosti;
import java.util.ArrayList;
import java.util.List;

/**
 * Hlavná trieda reprezentujúca hudobný gurt.
 */
public class Gurt {
    private final String nazov;
    private int fanovia;
    private double peniaze;
    private KariernaFaza faza;
    private int aktualnyTyzden;
    private final List<SimulovatelnaEntita> entity;
    private final List<Muzikant> muzikanti;
    private String poslednaSprava;

    /**
     * Vytvorí nový gurt so zadaným názvom a počiatočnými hodnotami.
     *
     * @param nazov názov gurtu
     */
    public Gurt(String nazov) {
        this.nazov = nazov;
        this.fanovia = 0;
        this.peniaze = 500.0;
        this.faza = KariernaFaza.GARAZ;
        this.aktualnyTyzden = 0;
        this.entity = new ArrayList<>();
        this.muzikanti = new ArrayList<>();
        this.poslednaSprava = "";
    }

    /**
     * Simuluje jeden týždeň kariéry gurtu.
     * Každý tretí týždeň sa generuje náhodná udalosť.
     */
    public void simulujTyzden() {
        this.aktualnyTyzden++;
        this.poslednaSprava = "";
        if (this.aktualnyTyzden % 3 == 0) {
            this.generujNahodnuUdalost();
        }
        for (SimulovatelnaEntita entita : this.entity) {
            entita.simuluj(this.aktualnyTyzden);
        }
        this.aktualizujFazu();
    }
    
     // SKANDAL 30%
     // OCENENIE 25%
     // ZRANENIE 20%
     // VIRALNY_KLIC 15%,
     // ODCHOD_CLENA 10%.
    private void generujNahodnuUdalost() {
        int[] vahy = {30, 25, 20, 15, 10};
        int celkovo = 0;
        for (int vaha : vahy) {
            celkovo += vaha;
        }
        int nahodne = (int)(Math.random() * celkovo);
        TypUdalosti typ;
        if (nahodne < 30) {
            typ = TypUdalosti.SKANDAL;
        } else if (nahodne < 55) {
            typ = TypUdalosti.OCENENIE;
        } else if (nahodne < 75) {
            typ = TypUdalosti.ZRANENIE;
        } else if (nahodne < 90) {
            typ = TypUdalosti.VIRALNY_KLIC;
        } else {
            typ = TypUdalosti.ODCHOD_CLENA;
        }
        int intenzita = (int)(Math.random() * 10) + 1;
        NahodnaUdalost udalost = new NahodnaUdalost(
            typ, intenzita, typ.name(), this);
        udalost.simuluj(this.aktualnyTyzden);
        if (this.poslednaSprava.isEmpty()) {
            this.poslednaSprava = "Udalost: " + typ.name()
                + " (intenzita " + intenzita + ")";
        }
    }

    private void aktualizujFazu() {
        if (this.fanovia >= 1_000_000) {
            this.faza = KariernaFaza.STADIUM;
        } else if (this.fanovia >= 100_000) {
            this.faza = KariernaFaza.SIGNED;
        } else if (this.fanovia >= 5_000) {
            this.faza = KariernaFaza.INDIE;
        } else if (this.fanovia >= 100) {
            this.faza = KariernaFaza.LOCAL;
        } else {
            this.faza = KariernaFaza.GARAZ;
        }
    }

    /**
     * Pridá simulovateľnú entitu do zoznamu entít gurtu.
     *
     * @param entita entita, ktorá sa má pridať
     */
    public void pridajEntitu(SimulovatelnaEntita entita) {
        this.entity.add(entita);
    }

    /**
     * Pridá muzikanta do gurtu a zároveň ho zaregistruje medzi simulovateľné entity.
     *
     * @param muzikant muzikant, ktorý sa má pridať
     */
    public void pridajMuzikanta(Muzikant muzikant) {
        this.muzikanti.add(muzikant);
        this.entity.add(muzikant);
    }

    /**
     * Pridá koncert do zoznamu simulovateľných entít gurtu.
     *
     * @param koncert koncert, ktorý sa má pridať
     */
    public void pridajKoncert(Koncert koncert) {
        this.entity.add(koncert);
    }

    /**
     * Vráti zoznam aktuálne aktívnych muzikantov gurtu.
     *
     * @return zoznam aktívnych muzikantov
     */
    public List<Muzikant> getAktivniMuzikanti() {
        List<Muzikant> aktivni = new ArrayList<>();
        for (Muzikant m : this.muzikanti) {
            if (m.isAktivny()) {
                aktivni.add(m);
            }
        }
        return aktivni;
    }

    /**
     * Vypočíta a vráti priemerný skill aktívnych muzikantov gurtu.
     *
     * @return priemerný skill, alebo 0 ak nie sú žiadni aktívni muzikanti
     */
    public double getPriemernySkill() {
        List<Muzikant> aktivni = this.getAktivniMuzikanti();
        if (aktivni.isEmpty()) {
            return 0;
        }
        int sucet = 0;
        for (Muzikant m : aktivni) {
            sucet += m.getSkill();
        }
        return (double)sucet / aktivni.size();
    }

    /**
     * Vráti počet muzikantov, ktorí sú pripravení na vystúpenie.
     *
     * @return počet pripravených muzikantov
     */
    public int getPocetPripravenych() {
        int pocet = 0;
        for (Muzikant m : this.muzikanti) {
            if (m.jePripraveny()) {
                pocet++;
            }
        }
        return pocet;
    }

    /**
     * Zmení počet fanov gurtu o zadanú hodnotu. Počet fanov neklesne pod nulu.
     *
     * @param pocet počet fanov na pridanie (záporná hodnota znamená úbytok)
     */
    public void pridajFanovanov(int pocet) {
        this.fanovia = Math.max(0, this.fanovia + pocet);
    }

    /**
     * Zmení stav financií gurtu o zadanú sumu.
     *
     * @param suma suma na pridanie (záporná hodnota znamená výdaj)
     */
    public void pridajPeniaze(double suma) {
        this.peniaze += suma;
    }

    /**
     * Nastaví poslednú správu o udalosti v gurte.
     *
     * @param sprava text správy
     */
    public void setPoslednaSprava(String sprava) {
        this.poslednaSprava = sprava;
    }

    /** @return počet fanov gurtu */
    public int getFanovia() {
        return this.fanovia;
    }

    /** @return aktuálny stav financií gurtu */
    public double getPeniaze() {
        return this.peniaze;
    }

    /** @return aktuálna kariérna fáza gurtu */
    public KariernaFaza getFaza() {
        return this.faza;
    }

    /** @return názov gurtu */
    public String getNazov() {
        return this.nazov;
    }

    /** @return posledná správa o udalosti */
    public String getPoslednaSprava() {
        return this.poslednaSprava;
    }

    /** @return číslo aktuálneho týždňa simulácie */
    public int getAktualnyTyzden() {
        return this.aktualnyTyzden;
    }

    /** @return počet aktívnych muzikantov */
    public int getPocetMuzikantov() {
        return this.getAktivniMuzikanti().size();
    }

    /** @return zoznam všetkých muzikantov vrátane neaktívnych */
    public List<Muzikant> getMuzikanti() {
        return this.muzikanti;
    }
}
