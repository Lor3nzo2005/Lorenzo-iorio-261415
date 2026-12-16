package it.unical.ingsw;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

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
    void CreazioneMacchinaCaffeConCapacitaCaffèMinoreOInferioreA0(){
        assertThrows(IllegalArgumentException.class, ()->new CoffeeMachine(30,-1));
        assertThrows(IllegalArgumentException.class, ()->new CoffeeMachine(30,0));

    }





}
