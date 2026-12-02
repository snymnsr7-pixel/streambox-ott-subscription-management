package com.streambox.model;

public class MobilePlan extends Subscription {

    public MobilePlan(String subscriberName, int months, int devices) {
        super(subscriberName, months, devices);
    }

    @Override
    public double calculatePlanCost(int months) {
        return months * 149.00;
    }

    @Override
    public double getExtraDeviceFee(int count) {
        return Math.max(0, count - 1) * 99.00;
    }

    @Override
    public String getPlanName() {
        return "Mobile";
    }
}
