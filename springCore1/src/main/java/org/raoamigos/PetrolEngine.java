package org.raoamigos;

import org.springframework.stereotype.Component;

@Component
public class PetrolEngine implements CarEngine {

    public void start() {
        System.out.println("Petrol Engine started");
    }
}
