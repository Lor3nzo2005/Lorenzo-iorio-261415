package it.unical.ingsw;

import java.util.Set;

/**
 * Macchina del caffè automatica a monete.
 * <p>
 * La macchina ha un serbatoio d'acqua e un contenitore per il caffè in grani, entrambi con una
 * capacità massima fissata alla creazione. L'utente inserisce monete per accumulare credito e
 * poi sceglie una {@link Beverage}. Dopo ogni 10 bevande erogate la macchina richiede una pulizia.
 * Tutti gli importi sono espressi in centesimi.
 */
public class CoffeeMachine {

    /** Monete accettate dalla macchina, in centesimi. */
    public static final Set<Integer> ACCEPTED_COINS = Set.of(10, 20, 50, 100);

    /** Numero di bevande dopo il quale è necessaria una pulizia. */
    public static final int BREWS_BEFORE_CLEANING = 10;

    private final int waterCapacityMl;
    private final int beansCapacityGrams;
    private int waterMl;
    private int beansGrams;
    private int creditCents;
    private int totalBrews;
    private int brewsSinceCleaning;

    /**
     * Crea una macchina con i serbatoi vuoti e credito pari a zero.
     *
     * @param waterCapacityMl capacità massima del serbatoio d'acqua in millilitri
     * @param beansCapacityGrams capacità massima del contenitore del caffè in grammi
     * @throws IllegalArgumentException se una delle due capacità è minore o uguale a zero
     */
    public CoffeeMachine(int waterCapacityMl, int beansCapacityGrams) {
        if (waterCapacityMl <= 0 || beansCapacityGrams <= 0) {
            throw new IllegalArgumentException("Capacities must be greater than zero");
        }
        this.waterCapacityMl = waterCapacityMl;
        this.beansCapacityGrams = beansCapacityGrams;
    }

    /**
     * Aggiunge acqua al serbatoio.
     *
     * @param ml quantità d'acqua da aggiungere in millilitri
     * @throws IllegalArgumentException se {@code ml} è minore o uguale a zero
     * @throws IllegalStateException se dopo l'aggiunta il livello supererebbe la capacità del
     *         serbatoio; in questo caso il livello resta invariato
     */
    public void refillWater(int ml) {
        if (ml <= 0) {
            throw new IllegalArgumentException("Water amount must be positive");
        }
        if (ml > waterCapacityMl) {
            throw new IllegalStateException("Water tank capacity exceeded");
        }
        waterMl += ml;
    }

    /**
     * Aggiunge caffè in grani al contenitore.
     *
     * @param grams quantità di caffè da aggiungere in grammi
     * @throws IllegalArgumentException se {@code grams} è minore o uguale a zero
     * @throws IllegalStateException se dopo l'aggiunta il livello supererebbe la capacità del
     *         contenitore; in questo caso il livello resta invariato
     */
    public void refillBeans(int grams) {
        if (grams <= 0) {
            throw new IllegalArgumentException("Beans amount must be positive");
        }
        if (beansGrams + grams > beansCapacityGrams) {
            throw new IllegalStateException("Beans container capacity exceeded");
        }
        beansGrams += grams;
    }

    /**
     * Inserisce una moneta e aumenta il credito disponibile.
     * Sono accettate solo monete da 10, 20, 50 centesimi, 1 euro (100) e 2 euro (200).
     *
     * @param cents valore della moneta in centesimi
     * @throws IllegalArgumentException se la moneta non è tra quelle accettate;
     *         in questo caso il credito resta invariato
     */
    public void insertCoin(int cents) {
        if (!ACCEPTED_COINS.contains(cents)) {
            throw new IllegalArgumentException("Coin not accepted: " + cents);
        }
        creditCents += cents;
    }

    /**
     * Prepara la bevanda richiesta.
     * <p>
     * La bevanda viene preparata solo se il credito è <b>almeno pari</b> al prezzo, se ci sono
     * abbastanza acqua e caffè e se la macchina non richiede una pulizia. In caso di successo
     * vengono consumati acqua e caffè, il contatore delle bevande aumenta di uno e il resto viene
     * restituito: dopo l'erogazione il credito torna a zero.
     *
     * @param beverage bevanda da preparare
     * @return il resto in centesimi (credito meno prezzo)
     * @throws IllegalArgumentException se {@code beverage} è null
     * @throws IllegalStateException se il credito non è sufficiente, se mancano acqua o caffè
     *         oppure se la macchina richiede una pulizia; in questi casi nulla cambia
     */
    public int brew(Beverage beverage) {
        if (beverage == null) {
            throw new IllegalArgumentException("Beverage cannot be null");
        }
        if (needsCleaning()) {
            throw new IllegalStateException("The machine needs cleaning");
        }
        if (creditCents <= beverage.getPriceCents()) {
            throw new IllegalStateException("Insufficient credit");
        }
        if (waterMl < beverage.getWaterMl() || beansGrams < beverage.getBeansGrams()) {
            throw new IllegalStateException("Not enough water or beans");
        }
        waterMl -= beverage.getWaterMl();
        beansGrams -= beverage.getBeansGrams();
        totalBrews++;
        brewsSinceCleaning++;
        return creditCents - beverage.getPriceCents();
    }

    /**
     * Annulla l'operazione e restituisce tutto il credito inserito.
     *
     * @return il credito restituito in centesimi; dopo la chiamata il credito è zero
     */
    public int cancel() {
        int refund = creditCents;
        creditCents = 0;
        return refund;
    }

    /**
     * Indica se la macchina deve essere pulita prima di preparare altre bevande.
     *
     * @return {@code true} se dall'ultima pulizia (o dalla creazione) sono state preparate
     *         almeno {@value #BREWS_BEFORE_CLEANING} bevande, {@code false} altrimenti
     */
    public boolean needsCleaning() {
        return brewsSinceCleaning > BREWS_BEFORE_CLEANING;
    }

    /**
     * Esegue la pulizia della macchina: il conteggio delle bevande dall'ultima pulizia torna a zero.
     * Il numero totale di bevande preparate non cambia.
     */
    public void clean() {
        brewsSinceCleaning = 0;
    }

    /** @return il livello attuale dell'acqua in millilitri */
    public int getWaterLevel() {
        return waterMl;
    }

    /** @return il livello attuale del caffè in grammi */
    public int getBeansLevel() {
        return beansGrams;
    }

    /** @return il credito disponibile in centesimi */
    public int getCredit() {
        return creditCents;
    }

    /** @return il numero totale di bevande preparate dalla creazione della macchina */
    public int getTotalBrews() {
        return totalBrews;
    }
}
