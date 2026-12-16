package it.unical.ingsw;

/**
 * Bevande che la macchina sa preparare. Per ognuna sono indicati
 * l'acqua necessaria (ml), il caffè necessario (grammi) e il prezzo (centesimi).
 */
public enum Beverage {
    ESPRESSO(30, 8, 100),
    LUNGO(60, 10, 120),
    CAPPUCCINO(40, 8, 150);

    private final int waterMl;
    private final int beansGrams;
    private final int priceCents;

    Beverage(int waterMl, int beansGrams, int priceCents) {
        this.waterMl = waterMl;
        this.beansGrams = beansGrams;
        this.priceCents = priceCents;
    }

    public int getWaterMl() {
        return waterMl;
    }

    public int getBeansGrams() {
        return beansGrams;
    }

    public int getPriceCents() {
        return priceCents;
    }
}
