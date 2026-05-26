package org.example.impl;

import org.example.api.GreetingInterface;

// Providing Implementation for GreetingInterface
// And provided the service file in META-INF.services = org.example.api.GreetingInterface
public class GreetingImplementation implements GreetingInterface {
    @Override
    public void greet() {
        System.out.println("Welcome Dear , Good Morning :)");
    }

    @Override
    public void akal() {
        System.out.println("Sat Shri Akal JI :)");
    }
}
