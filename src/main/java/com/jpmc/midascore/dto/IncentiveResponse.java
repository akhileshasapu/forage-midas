package com.jpmc.midascore.dto;

public class IncentiveResponse {
    private String incentiveType;
    private double amount;

    // Getters and setters
    public String getIncentiveType() {
        return incentiveType;
    }

    public void setIncentiveType(String incentiveType) {
        this.incentiveType = incentiveType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "IncentiveResponse{" +
                "incentiveType='" + incentiveType + '\'' +
                ", amount=" + amount +
                '}';
    }
}
