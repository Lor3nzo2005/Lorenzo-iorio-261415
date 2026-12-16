package it.unical.ingsw;

import org.junit.jupiter.api.BeforeEach;

public class CoffeeMachineTest {
    private CoffeeMachine cf;
    @BeforeEach
    void setUp(){
        cf = new CoffeeMachine(200,90);

    }

}
