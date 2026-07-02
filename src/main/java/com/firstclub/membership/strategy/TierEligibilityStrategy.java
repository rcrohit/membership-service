package com.firstclub.membership.strategy;


import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.enums.CriteriaType;

public interface TierEligibilityStrategy {

    CriteriaType supportedCriteria();

    boolean isEligible(UserProfile user,
                       TierRule rule);

}
