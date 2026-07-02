package com.firstclub.membership.util;

import com.firstclub.membership.dto.response.MembershipResponse;
import com.firstclub.membership.dto.response.PlanResponse;
import com.firstclub.membership.dto.response.TierResponse;
import com.firstclub.membership.entity.Benefit;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.Subscription;

import java.util.stream.Collectors;

public final class MembershipMapper {

    private MembershipMapper() {
    }

    public static PlanResponse toPlanResponse(MembershipPlan plan) {

        return new PlanResponse(
                plan.getId(),
                plan.getName(),
                plan.getDuration().name(),
                plan.getPrice(),
                plan.isActive());
    }

    public static TierResponse toTierResponse(MembershipTier tier) {

        return new TierResponse(
                tier.getId(),
                tier.getTierType().name(),
                tier.getBenefits()
                        .stream()
                        .map(Benefit::getDescription)
                        .collect(Collectors.toList()),
                tier.isActive());
    }

    public static MembershipResponse toMembershipResponse(
            Subscription subscription) {

        return new MembershipResponse(
                subscription.getId(),
                subscription.getUserId(),
                subscription.getPlan().getName(),
                subscription.getTier().getTierType().name(),
                subscription.getPlan().getPrice(),
                subscription.getStartDate(),
                subscription.getExpiryDate(),
                subscription.getStatus().name());
    }
}