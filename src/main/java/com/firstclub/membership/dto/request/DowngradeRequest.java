package com.firstclub.membership.dto.request;

import jakarta.validation.constraints.NotNull;

public record DowngradeRequest(

        @NotNull(message = "Subscription Id is required")
        Long subscriptionId,

        @NotNull(message = "Requested Tier Id is required")
        Long tierId

) {
}
