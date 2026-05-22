package bandsimulator.entity;

import bandsimulator.exception.NeplatnyMuzikantException;

/**
 * Hudobník — člen gurtu.
 */
public class Muzikant implements SimulovatelnaEntita {
    private final String meno;
    private final String nastroj;
    private int skill;
    private int energia;
    private boolean aktivny;

    /**
     * Vytvorí nového muzikanta so zadanými parametrami.
     *
     * @param meno    meno muzikanta, nesmie byť prázdne
     * @param nastroj nástroj, na ktorý muzikant hrá, nesmie byť prázdny
     * @param skill   úroveň zručnosti v rozsahu 1 až 100
     * @throws NeplatnyMuzikantException ak je meno alebo nástroj prázdny,
     *                                   alebo skill mimo rozsahu
     */
    public Muzikant(String meno, String nastroj, int skill)
            throws NeplatnyMuzikantException {
        if (meno == null || meno.trim().isEmpty()) {
            throw new NeplatnyMuzikantException("Meno nesmie byť prázdne.");
        }
        if (skill < 1 || skill > 100) {
            throw new NeplatnyMuzikantException(
                "Skill musí byť v rozsahu 1–100, zadané: " + skill);
        }
        if (nastroj == null || nastroj.trim().isEmpty()) {
            throw new NeplatnyMuzikantException("Nástroj nesmie byť prázdny.");
        }
        this.meno = meno.trim();
        this.nastroj = nastroj.trim();
        this.skill = skill;
        this.energia = 100;
        this.aktivny = true;
    }

    /**
     * Simuluje jeden týždeň muzikanta — ak je aktívny, vykoná nácvik.
     *
     * @param tyzdne aktuálny týždeň simulácie
     */
    @Override
    public void simuluj(int tyzdne) {
        if (!this.aktivny) {
            return;
        }
        this.nacvicuj();
    }

    /**
     * Vykoná nácvik — zvýši skill a zníži energiu.
     * Ak je energia pod 20, muzikant si oddýchne namiesto nácviku.
     */
    public void nacvicuj() {
        if (this.energia < 20) {
            this.energia = Math.min(100, this.energia + 20);
            return;
        }
        double koeficient = 1.0 - (this.skill / 200.0);
        int zisk = (int)(Math.random() * 5 * koeficient) + 1;
        this.skill = Math.min(100, this.skill + zisk);
        this.energia -= (int)(Math.random() * 15) + 5;
    }

    /**
     * Vráti, či je muzikant pripravený na vystúpenie.
     *
     * @return true ak je muzikant aktívny a má dostatok energie
     */
    public boolean jePripraveny() {
        return this.aktivny && this.energia >= 20;
    }

    /**
     * Zraní muzikanta — nastaví jeho energiu na nulu.
     */
    public void zran() {
        this.energia = 0;
    }

    /**
     * Deaktivuje muzikanta — vyradí ho z gurtu.
     */
    public void deaktivuj() {
        this.aktivny = false;
    }

    /**
     * Vráti úroveň muzikanta na základe jeho skillu.
     *
     * @return úroveň muzikanta
     */
    public UrovenMuzikanta getUroven() {
        if (this.skill >= 81) {
            return UrovenMuzikanta.LEGENDA;
        } else if (this.skill >= 61) {
            return UrovenMuzikanta.HVIEZDA;
        } else if (this.skill >= 41) {
            return UrovenMuzikanta.PROFESIONAL;
        } else if (this.skill >= 21) {
            return UrovenMuzikanta.AMATER;
        } else {
            return UrovenMuzikanta.ZACIATOCNIK;
        }
    }

    /** @return meno muzikanta */
    public String getMeno() {
        return this.meno;
    }

    /** @return aktuálna úroveň zručnosti muzikanta */
    public int getSkill() {
        return this.skill;
    }

    /** @return aktuálna energia muzikanta */
    public int getEnergia() {
        return this.energia;
    }

    /** @return nástroj, na ktorý muzikant hrá */
    public String getNastroj() {
        return this.nastroj;
    }

    /** @return true ak je muzikant aktívny */
    public boolean isAktivny() {
        return this.aktivny;
    }

    /**
     * Vráti textovú reprezentáciu muzikanta s menom, nástrojom, skillom a úrovňou.
     *
     * @return textová reprezentácia muzikanta
     */
    @Override
    public String toString() {
        return this.meno + " (" + this.nastroj + ") "
            + "skill:" + this.skill + " "
            + this.getUroven().name();
    }
}