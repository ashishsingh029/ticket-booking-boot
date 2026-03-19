package com.cognizant.tbs.utils;

import java.util.Random;
import java.util.UUID;

public class TicketUtils {
    public String generatePNR() {
        return UUID.randomUUID().
                toString().
                replace("-", "").
                substring(0,7).
                toUpperCase();
    }
    public String generateStatus() {
        return new Random().nextBoolean() ? "CNF" : "WL";
    }
    public double generateFare() {
        return new Random().nextDouble(1000, 3000);
    }
}
