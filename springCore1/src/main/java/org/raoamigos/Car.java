package org.raoamigos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car {

    private final CarEngine engine;


//    This is Setter Injection
//    public void setEngine(Engine engine) {
//        this.engine = engine;
//    }

//    This is constructor injection
//    public Car(Engine engine) {
//        this.engine = engine;
//    }

//    By using annoatations modern way
//    @Autowired
//    public Car(Engine engine) {
//        this.engine = engine;
//    }


    @Autowired
    public Car(@Qualifier("petrolEngine") CarEngine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Car is driving...");
    }

}
