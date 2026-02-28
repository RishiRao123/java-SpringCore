package org.raoamigos;

import org.springframework.stereotype.Component;

@Component
public class DieselEngine implements CarEngine {

    public void start() {
        System.out.println("DieselEngine started");
    }
}
