package com.streambox.model;

public class PremiumPlan extends Subscription {

    private int profiles;

    public PremiumPlan(String subscriberName, int months, int devices, int profiles) {
        super(subscriberName, months, devices);
        if (profiles < 1 || profiles > 6) {
            throw new IllegalArgumentException("Profiles must be between 1 and 6");
        }
        this.profiles = profiles;
    }

    public int getProfiles() {
        return profiles;
    }

    @Override
    public double calculatePlanCost(int months) {
        return months * (649.00 + 25.00 * (profiles - 1));
    }

    @Override
    public double getExtraDeviceFee(int count) {
        return 0.0;
    }

    @Override
    public String getPlanName() {
        return "Premium";
    }
}
