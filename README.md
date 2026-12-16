# Coffee Machine

Piccolo progetto Maven che simula una **macchina del caffè automatica a monete**. Non c'è interfaccia grafica: tutta la logica si trova nella classe `CoffeeMachine` (package `it.unical.ingsw`), insieme all'enum `Beverage`.

Il comportamento atteso di ogni metodo è descritto nei commenti **Javadoc** della classe; qui sotto le stesse regole in forma riassunta. Se il codice si comporta diversamente da queste regole, è il codice a essere sbagliato.

## Bevande

| Bevanda | Acqua (ml) | Caffè (g) | Prezzo |
|---|---|---|---|
| `ESPRESSO` | 30 | 8 | 1,00 € (100) |
| `LUNGO` | 60 | 10 | 1,20 € (120) |
| `CAPPUCCINO` | 40 | 8 | 1,50 € (150) |

Tutti gli importi sono in **centesimi**.

## Regole

- **Creazione** – `new CoffeeMachine(capacitàAcqua, capacitàCaffè)`: serbatoi vuoti e credito zero. Una capacità minore o uguale a zero → `IllegalArgumentException`.
- **Rifornimento** – `refillWater(ml)` e `refillBeans(grams)`: quantità minore o uguale a zero → `IllegalArgumentException`. Se dopo l'aggiunta il livello **supererebbe la capacità** → `IllegalStateException` e il livello resta invariato. Riempire **esattamente fino alla capacità** è consentito.
- **Monete** – `insertCoin(cents)`: sono accettate solo monete da **10, 20, 50, 100 e 200** centesimi, che si sommano al credito. Qualsiasi altro valore → `IllegalArgumentException` e il credito resta invariato.
- **Erogazione** – `brew(beverage)`: la bevanda viene preparata solo se il credito è **almeno pari** al prezzo, ci sono abbastanza acqua e caffè e la macchina non richiede pulizia. In caso di successo consuma acqua e caffè, aumenta di uno il numero di bevande, restituisce il **resto** (credito − prezzo) e **azzera il credito**. Altrimenti → `IllegalStateException` e non cambia nulla. `beverage` null → `IllegalArgumentException`.
- **Annullamento** – `cancel()`: restituisce tutto il credito e lo azzera.
- **Pulizia** – dopo **10 bevande** dall'ultima pulizia (o dalla creazione) `needsCleaning()` restituisce `true` e `brew` non è più possibile. `clean()` azzera il conteggio dall'ultima pulizia, ma non il totale restituito da `getTotalBrews()`.
- **Lettura dello stato** – `getWaterLevel()`, `getBeansLevel()`, `getCredit()`, `getTotalBrews()`.

## Avvio dei test

```shell
mvn test
```
