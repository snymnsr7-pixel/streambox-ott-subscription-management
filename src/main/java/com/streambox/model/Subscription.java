package com.streambox.model;

import com.streambox.contract.SubscriptionCharges;
import com.streambox.exception.InvalidSubscriptionException;

public abstract class Subscription implements SubscriptionCharges {

    private static int counter = 25001;

    private int subscriptionId;
    private String subscriberName;
    private int months;
    private int devices;

    public Subscription(String subscriberName, int months, int devices) {
        this.subscriptionId = counter++;
        this.subscriberName = subscriberName;
        this.months = months;
        this.devices = devices;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public String getSubscriberName() {
        return subscriberName;
    }

    public int getMonths() {
        return months;
    }

    public int getDevices() {
        return devices;
    }

    public void validateSubscription() throws InvalidSubscriptionException {
        if (months < 1 || months > MAX_MONTHS) {
            throw new InvalidSubscriptionException("Months must be between 1 and 24");
        }
        if (devices < 1) {
            throw new InvalidSubscriptionException("At least 1 device is needed");
        }
        if (devices > MAX_DEVICES) {
            throw new InvalidSubscriptionException("Devices cannot exceed 4");
        }
    }

    @Override
    public double calculateCost() throws InvalidSubscriptionException {
        validateSubscription();
        double subTotal = calculatePlanCost(months) + getExtraDeviceFee(devices);
        return subTotal + (subTotal * GST);
    }

    public double calculateCost(boolean prepaid) throws InvalidSubscriptionException {
        double total = calculateCost();
        if (prepaid) {
            return total - (total * PREPAY_DISCOUNT);
        }
        return total;
    }

    public void displaySubscription() throws InvalidSubscriptionException {
        double total = calculateCost();
        System.out.println("Subscription Id: " + subscriptionId);
        System.out.println("Subscriber Name: " + subscriberName);
        System.out.println("Plan: " + getPlanName());
        System.out.println("Months: " + months);
        System.out.println("Devices: " + devices);
        System.out.println(String.format("Total Cost: %.2f", total));
    }

    public abstract double calculatePlanCost(int months);

    public abstract double getExtraDeviceFee(int count);

    public abstract String getPlanName();
}
