package com.firstclub.membership.entity;


import com.firstclub.membership.enums.PlanDuration;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MembershipPlan {

    private Long id;
    private String name;
    private PlanDuration duration;
    private BigDecimal price;
    private boolean active;
}
