package com.streambox.model;

public class StandardPlan extends Subscription {

    public StandardPlan(String subscriberName, int months, int devices) {
        super(subscriberName, months, devices);
    }

    @Override
    public double calculatePlanCost(int months) {
        int firstSlab = Math.min(months, 12);
        int secondSlab = Math.max(0, months - 12);
        return (firstSlab * 499.00) + (secondSlab * 449.00);
    }

    @Override
    public double getExtraDeviceFee(int count) {
        return Math.max(0, count - 2) * 79.00;
    }

    @Override
    public String getPlanName() {
        return "Standard";
    }
}
