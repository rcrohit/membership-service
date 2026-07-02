package com.firstclub.membership.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MembershipResponse(

        Long subscriptionId,

        Long userId,

        String plan,

        String tier,

        BigDecimal planPrice,

        LocalDate startDate,

        LocalDate expiryDate,

        String status

) {
}
