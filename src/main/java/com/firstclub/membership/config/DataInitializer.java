package com.firstclub.membership.config;

import com.firstclub.membership.entity.Benefit;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.enums.BenefitType;
import com.firstclub.membership.enums.CriteriaType;
import com.firstclub.membership.enums.MembershipTierType;
import com.firstclub.membership.enums.PlanDuration;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;
    private final UserRepository userRepository;

    @PostConstruct
    public void loadData() {

        loadPlans();
        loadTiers();
        loadUsers();
    }

    private void loadPlans() {

        planRepository.save(
                MembershipPlan.builder()
                        .name("Monthly")
                        .duration(PlanDuration.MONTHLY)
                        .price(BigDecimal.valueOf(99))
                        .active(true)
                        .build());

        planRepository.save(
                MembershipPlan.builder()
                        .name("Quarterly")
                        .duration(PlanDuration.QUARTERLY)
                        .price(BigDecimal.valueOf(249))
                        .active(true)
                        .build());

        planRepository.save(
                MembershipPlan.builder()
                        .name("Yearly")
                        .duration(PlanDuration.YEARLY)
                        .price(BigDecimal.valueOf(899))
                        .active(true)
                        .build());
    }

    private void loadTiers() {

        MembershipTier silver =
                MembershipTier.builder()
                        .tierType(MembershipTierType.SILVER)
                        .active(true)
                        .tierRule(
                                TierRule.builder()
                                        .criteriaType(CriteriaType.ORDER_COUNT)
                                        .value("5")
                                        .build())
                        .benefits(List.of(
                                Benefit.builder()
                                        .type(BenefitType.FREE_DELIVERY)
                                        .value("YES")
                                        .description("Free delivery on eligible orders")
                                        .build(),
                                Benefit.builder()
                                        .type(BenefitType.DISCOUNT)
                                        .value("5")
                                        .description("5% Discount")
                                        .build()))
                        .build();

        MembershipTier gold =
                MembershipTier.builder()
                        .tierType(MembershipTierType.GOLD)
                        .active(true)
                        .tierRule(
                                TierRule.builder()
                                        .criteriaType(CriteriaType.ORDER_VALUE)
                                        .value("10000")
                                        .build())
                        .benefits(List.of(
                                Benefit.builder()
                                        .type(BenefitType.FREE_DELIVERY)
                                        .value("YES")
                                        .build(),
                                Benefit.builder()
                                        .type(BenefitType.DISCOUNT)
                                        .value("10")
                                        .build(),
                                Benefit.builder()
                                        .type(BenefitType.EARLY_ACCESS)
                                        .value("YES")
                                        .build()))
                        .build();

        MembershipTier platinum =
                MembershipTier.builder()
                        .tierType(MembershipTierType.PLATINUM)
                        .active(true)
                        .tierRule(
                                TierRule.builder()
                                        .criteriaType(CriteriaType.COHORT)
                                        .value("VIP")
                                        .build())
                        .benefits(List.of(
                                Benefit.builder()
                                        .type(BenefitType.FREE_DELIVERY)
                                        .value("YES")
                                        .build(),
                                Benefit.builder()
                                        .type(BenefitType.DISCOUNT)
                                        .value("20")
                                        .build(),
                                Benefit.builder()
                                        .type(BenefitType.EARLY_ACCESS)
                                        .value("YES")
                                        .build(),
                                Benefit.builder()
                                        .type(BenefitType.PRIORITY_SUPPORT)
                                        .value("YES")
                                        .build()))
                        .build();

        tierRepository.save(silver);
        tierRepository.save(gold);
        tierRepository.save(platinum);
    }

    private void loadUsers() {

        userRepository.save(
                UserProfile.builder()
                        .userName("Rohit")
                        .monthlyOrderCount(8)
                        .monthlyOrderValue(BigDecimal.valueOf(6500))
                        .cohort("NORMAL")
                        .build());

        userRepository.save(
                UserProfile.builder()
                        .userName("Amit")
                        .monthlyOrderCount(20)
                        .monthlyOrderValue(BigDecimal.valueOf(15000))
                        .cohort("VIP")
                        .build());

        userRepository.save(
                UserProfile.builder()
                        .userName("Rahul")
                        .monthlyOrderCount(2)
                        .monthlyOrderValue(BigDecimal.valueOf(1200))
                        .cohort("NORMAL")
                        .build());
    }
}
