package bandsimulator.core;

/**
 * Kariérna fáza gurtu podľa počtu fanúšikov.
 */
public enum KariernaFaza {
    /** Začínajúci gurt, 0 až 99 fanúšikov. */
    GARAZ,
    /** Lokálne známy gurt, 100 až 4 999 fanúšikov. */
    LOCAL,
    /** Nezávislý gurt, 5 000 až 99 999 fanúšikov. */
    INDIE,
    /** Gurt pod zmluvou, 100 000 až 999 999 fanúšikov. */
    SIGNED,
    /** Štadiónoví hráči, 1 000 000 a viac fanúšikov. */
    STADIUM
}
