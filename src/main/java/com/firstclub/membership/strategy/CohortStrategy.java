package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.enums.CriteriaType;
import org.springframework.stereotype.Component;

@Component
public class CohortStrategy implements TierEligibilityStrategy {

    @Override
    public CriteriaType supportedCriteria() {
        return CriteriaType.COHORT;
    }

    @Override
    public boolean isEligible(UserProfile user,
                              TierRule rule) {

        return user.getCohort()
                .equalsIgnoreCase(rule.getValue());
    }
}
