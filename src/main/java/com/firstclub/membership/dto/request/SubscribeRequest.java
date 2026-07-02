package com.firstclub.membership.dto.request;

import jakarta.validation.constraints.NotNull;

public record SubscribeRequest(

        @NotNull(message = "User Id is required")
        Long userId,

        @NotNull(message = "Plan Id is required")
        Long planId,

        @NotNull(message = "Tier Id is required")
        Long tierId

) {
}
