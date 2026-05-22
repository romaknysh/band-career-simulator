package bandsimulator.entity;

/**
 * Rozhranie pre všetky entity ktoré sa simulujú každý týždeň.
 */
public interface SimulovatelnaEntita {
    /**
     * Simuluje jeden týždeň entity.
     *
     * @param tyzdne aktuálny týždeň simulácie
     */
    void simuluj(int tyzdne);
}
