package org.example.impl;

import org.example.api.GreetingInterface;

// Providing Implementation for GreetingInterface
// And provided the service file in META-INF.services = org.example.api.GreetingInterface
public class AdvanceGreetingImplementation implements GreetingInterface {
    @Override
    public void greet() {
        System.out.println("Good Morning Agent it's 6:00 AM and the weather is : 25 degree");
    }

    @Override
    public void akal() {
        System.out.println("Sat Shri akal ji Waheguru ji ka khalsa waheguru ji ke fateh");
    }
}
