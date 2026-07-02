package com.firstclub.membership.entity;

import com.firstclub.membership.enums.BenefitType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Benefit {

    private  Long id;
    private BenefitType type;
    private  String value;

    private  String description;
}
