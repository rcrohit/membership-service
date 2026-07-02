package com.firstclub.membership.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {

    private Long id;

    private String userName;

    private int monthlyOrderCount;

    private BigDecimal monthlyOrderValue;

    private String cohort;

}
