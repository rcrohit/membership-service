package com.firstclub.membership.entity;

import com.firstclub.membership.enums.MembershipTierType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MembershipTier {

    private Long id;

    // THIS MUST BE MembershipTierType
    private MembershipTierType tierType;

    private List<Benefit> benefits;

    private TierRule tierRule;

    private boolean active;

}
