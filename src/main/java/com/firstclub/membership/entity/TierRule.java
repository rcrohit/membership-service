package com.firstclub.membership.entity;

import com.firstclub.membership.enums.CriteriaType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TierRule {

    private Long id;
    private CriteriaType criteriaType;
    private  String value;
}
