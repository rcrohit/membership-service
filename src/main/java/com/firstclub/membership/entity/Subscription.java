package com.firstclub.membership.entity;


import com.firstclub.membership.enums.SubscriptionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {

    private Long id;

    private Long userId;

    private MembershipPlan plan;

    private MembershipTier tier;

    private LocalDate startDate;

    private LocalDate expiryDate;

    private SubscriptionStatus status;

    private Long version;

}