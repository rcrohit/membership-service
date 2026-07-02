package com.firstclub.membership.enums;

public enum MembershipTierType {

    SILVER(1),
    GOLD(2),
    PLATINUM(3);

    private final int priority;

    MembershipTierType(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}