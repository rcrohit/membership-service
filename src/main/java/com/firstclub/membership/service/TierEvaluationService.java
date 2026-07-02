package com.firstclub.membership.service;

import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.factory.TierStrategyFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class TierEvaluationService {

    private final TierStrategyFactory factory;

    public TierEvaluationService(TierStrategyFactory factory) {
        this.factory = factory;
    }

    public MembershipTier evaluateTier(
            UserProfile user,
            List<MembershipTier> tiers) {

        return tiers.stream()

                .filter(MembershipTier::isActive)

                .filter(tier -> factory
                        .getStrategy(
                                tier.getTierRule()
                                        .getCriteriaType())
                        .isEligible(
                                user,
                                tier.getTierRule()))

                .max(Comparator.comparingInt(
                        tier -> tier.getTierType()
                                .getPriority()))

                .orElseThrow(() ->
                        new RuntimeException(
                                "No eligible tier found"));
    }
}
