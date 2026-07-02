package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.enums.CriteriaType;
import org.springframework.stereotype.Component;

@Component
public class OrderCountStrategy implements TierEligibilityStrategy {

    @Override
    public CriteriaType supportedCriteria() {
        return CriteriaType.ORDER_COUNT;
    }

    @Override
    public boolean isEligible(UserProfile user,
                              TierRule rule) {

        int requiredOrders = Integer.parseInt(rule.getValue());

        return user.getMonthlyOrderCount() >= requiredOrders;
    }
}
