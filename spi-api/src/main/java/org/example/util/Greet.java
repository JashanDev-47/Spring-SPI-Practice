package org.example.util;

import org.example.api.GreetingInterface;

import java.util.Iterator;
import java.util.ServiceLoader;


//Class Providing the basic utility for SPI;
public class Greet {

    private final static String DEFAULT_PROVIDER = "org.example.impl.GreetingImplementation";

    public static GreetingInterface provider(){
        return provider(DEFAULT_PROVIDER);
    }

    public static GreetingInterface provider(String providerName) {
        ServiceLoader<GreetingInterface> loader = ServiceLoader.load(GreetingInterface.class);
        Iterator<GreetingInterface> iterator = loader.iterator();
        while (iterator.hasNext()) {
            GreetingInterface curr = iterator.next();
            if (providerName.equals(curr.getClass().getName())) {
                return curr;
            }
        }
        throw new RuntimeException("No provider found");
    }
}
