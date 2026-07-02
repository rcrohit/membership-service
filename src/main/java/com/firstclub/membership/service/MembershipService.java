package com.firstclub.membership.service;

import com.firstclub.membership.dto.request.SubscribeRequest;
import com.firstclub.membership.dto.response.MembershipResponse;
import org.springframework.stereotype.Service;

@Service
public class MembershipService {

    private final SubscriptionService subscriptionService;

    public MembershipService(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    public MembershipResponse subscribe(SubscribeRequest request) {
        return subscriptionService.subscribe(request);
    }

    public MembershipResponse upgrade(Long subscriptionId) {
        return subscriptionService.upgrade(subscriptionId);
    }

    public MembershipResponse downgrade(Long subscriptionId) {
        return subscriptionService.downgrade(subscriptionId);
    }

    public void cancel(Long subscriptionId) {
        subscriptionService.cancel(subscriptionId);
    }

    public MembershipResponse getMembership(Long userId) {
        return subscriptionService.getMembership(userId);
    }
}
