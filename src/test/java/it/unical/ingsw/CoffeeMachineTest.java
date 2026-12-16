package it.unical.ingsw;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CoffeeMachineTest {
    private CoffeeMachine cf;
    @BeforeEach
    void setUp(){
        cf = new CoffeeMachine(200,90);

    }

    @Test
    void CreazioneMacchinaCaffeConCapacitaAcquaMinoreOInferioreA0(){

        assertThrows(IllegalArgumentException.class, ()->new CoffeeMachine(-1,90));
        assertThrows(IllegalArgumentException.class, ()->new CoffeeMachine(0,90));
    }

    @Test
    void CreazioneMacchinaCaffeConCapacitaCaffeMinoreOInferioreA0(){
        assertThrows(IllegalArgumentException.class, ()->new CoffeeMachine(30,-1));
        assertThrows(IllegalArgumentException.class, ()->new CoffeeMachine(30,0));

    }

    @Test
    void RifornimentoAcquaMinoreOInferioreA0Millilitri(){
        assertThrows(IllegalArgumentException.class, () -> cf.refillWater(-1));
        assertThrows(IllegalArgumentException.class, () -> cf.refillWater(0));
    }

    @Test
    void RifornimentoAcquaSuperioreAllaCapacitaMax(){
        assertThrows(IllegalStateException.class, () -> cf.refillWater(201));

    }

    @Test
    void RifornimentoAcquaPariAllaCapMax(){
        assertDoesNotThrow(() -> cf.refillWater(200));

    }


    @Test
    /*
    BUG: Se il serbatoio è pieno, puoi comunque rifornirlo basta che metti un numero di millilitri
    inferirore alla capacità massima. NON VA BENE
    */
    void RifornimentoAcquaCheSuperaLaCapacitaMax(){
        cf.refillWater(100);
        cf.refillWater(100);
        assertThrows(IllegalStateException.class, ()-> cf.refillWater(20));
    }



    @Test
    void RifornimentoCaffeMinoreOInferioreA0Grammi(){
        assertThrows(IllegalArgumentException.class, () -> cf.refillBeans(-1));
        assertThrows(IllegalArgumentException.class, () -> cf.refillBeans(0));
    }


    @Test
    void RifornimentoCaffeSuperioreAllaCapacitaMax(){
        assertThrows(IllegalStateException.class, () -> cf.refillBeans(91));

    }

    @Test
    void RifornimentoCaffePariAllaCapMax(){
        assertDoesNotThrow(() -> cf.refillBeans(90));

    }


    @Test
    void RifornimentoCaffeCheSuperaLaCapacitaMax(){
        cf.refillBeans(50);
        cf.refillBeans(40);
        assertThrows(IllegalStateException.class, ()-> cf.refillBeans(10));
    }


    @Test //BUG: La moneta di 2,00 euro (ossia 200) non è accettata dalla macchinetta
    void VerificaCorrettaAccettazioneDelleMoneteConsentite(){

        assertAll(
                ()->assertDoesNotThrow( ()->cf.insertCoin(10)),
                ()->assertDoesNotThrow( ()->cf.insertCoin(20)),
                ()->assertDoesNotThrow( ()->cf.insertCoin(50)),
                ()->assertDoesNotThrow( ()->cf.insertCoin(100)),
                ()->assertDoesNotThrow( ()->cf.insertCoin(200))
        );
    }

    @Test
    void VerificaCorrettaNonAccettazioneDelleMoneteNonConsentite(){

        assertAll(
                ()->assertThrows(IllegalArgumentException.class, ()->cf.insertCoin(5)),
                ()->assertThrows(IllegalArgumentException.class, ()->cf.insertCoin(1))

        );

    }


    @Test
    void VerificaCorrettoAnnullamentoDiUnOperazione(){

        cf.insertCoin(20);
        assertAll(
                () -> assertEquals(20,cf.cancel()),
                () -> assertEquals(0,cf.getCredit())
        );
    }

    @Test //BUG: Non consnete di aqcuistare bevande con prezzo pari al credito presente
    void AcquistoBevandaConPrezzoPariAlCredito(){
        cf.insertCoin(100);
        cf.refillWater(100);
        cf.refillBeans(50);

        assertDoesNotThrow( ()-> cf.brew(Beverage.ESPRESSO));

    }
}
