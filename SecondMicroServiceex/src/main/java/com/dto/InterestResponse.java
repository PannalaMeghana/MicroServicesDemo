package com.dto;

public class InterestResponse {
    private double principal;
    private int rateOfInterest;
    private int years;
    private double simpleInterest;

    public InterestResponse(double principal, int rateOfInterest,
                            int years, double simpleInterest) {
        this.principal = principal;
        this.rateOfInterest = rateOfInterest;
        this.years = years;
        this.simpleInterest = simpleInterest;
    }
    public double getPrincipal() {
        return principal;
    }

    public int getRateOfInterest() {
        return rateOfInterest;
    }

    public int getYears() {
        return years;
    }

    public double getSimpleInterest() {
        return simpleInterest;
    }
}
