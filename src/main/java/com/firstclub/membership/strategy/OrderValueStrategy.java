package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.enums.CriteriaType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderValueStrategy implements TierEligibilityStrategy {

    @Override
    public CriteriaType supportedCriteria() {
        return CriteriaType.ORDER_VALUE;
    }

    @Override
    public boolean isEligible(UserProfile user,
                              TierRule rule) {

        BigDecimal required =
                new BigDecimal(rule.getValue());

        return user.getMonthlyOrderValue()
                .compareTo(required) >= 0;
    }
}
