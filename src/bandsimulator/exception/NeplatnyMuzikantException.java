package bandsimulator.exception;

/**
 * Výnimka pre neplatný vstup pri vytváraní hudobníka.
 */
public class NeplatnyMuzikantException extends Exception {
    /**
     * Vytvorí novú výnimku so zadanou správou.
     *
     * @param sprava popis dôvodu vzniku výnimky
     */
    public NeplatnyMuzikantException(String sprava) {
        super(sprava);
    }
}
