package com.firstclub.membership.dto.response;

import java.math.BigDecimal;

public record PlanResponse(

        Long id,

        String name,

        String duration,

        BigDecimal price,

        boolean active

) {
}