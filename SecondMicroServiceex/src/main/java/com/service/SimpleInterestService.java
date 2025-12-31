package com.service;

import org.springframework.stereotype.Service;

@Service
public class SimpleInterestService {

    private static final int ROI = 10;

    public double calculateInterest(double principal, int years) {
        return (principal * ROI / 100) * years;
    }
}

