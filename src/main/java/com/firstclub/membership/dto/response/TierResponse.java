package com.firstclub.membership.dto.response;

import java.util.List;

public record TierResponse(

        Long id,

        String tier,

        List<String> benefits,

        boolean active

) {
}
