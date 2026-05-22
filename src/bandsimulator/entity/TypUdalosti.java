package bandsimulator.entity;

/**
 * Typ náhodnej udalosti ktorá môže postihnúť gurt
 */
public enum TypUdalosti {
    /** Škandál — znižuje počet fanúšikov (váha 30 %). */
    SKANDAL,
    /** Ocenenie — zvyšuje počet fanúšikov (váha 25 %). */
    OCENENIE,
    /** Zranenie člena — znižuje energiu náhodného muzikanta (váha 20 %). */
    ZRANENIE,
    /** Virálny klip — zdvojnásobí počet fanúšikov (váha 15 %). */
    VIRALNY_KLIC,
    /** Odchod člena — deaktivuje náhodného muzikanta (váha 10 %). */
    ODCHOD_CLENA
}
