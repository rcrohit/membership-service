package com.firstclub.membership.factory;

import com.firstclub.membership.enums.CriteriaType;
import com.firstclub.membership.strategy.TierEligibilityStrategy;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class TierStrategyFactory {

    private final List<TierEligibilityStrategy> strategies;

    private final Map<CriteriaType,
            TierEligibilityStrategy> strategyMap =
            new EnumMap<>(CriteriaType.class);

    public TierStrategyFactory(
            List<TierEligibilityStrategy> strategies) {

        this.strategies = strategies;
    }

    @PostConstruct
    public void init() {

        strategies.forEach(strategy ->
                strategyMap.put(
                        strategy.supportedCriteria(),
                        strategy));

    }

    public TierEligibilityStrategy getStrategy(
            CriteriaType criteriaType) {

        TierEligibilityStrategy strategy =
                strategyMap.get(criteriaType);

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "No strategy found for " + criteriaType);
        }

        return strategy;
    }
}
