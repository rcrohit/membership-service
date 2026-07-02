package com.firstclub.membership.repository;


import com.firstclub.membership.entity.Subscription;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class SubscriptionRepository
        extends AbstractInMemoryRepository<Subscription> {

    public Optional<Subscription> findByUserId(Long userId) {

        return storage.values()
                .stream()
                .filter(subscription ->
                        subscription.getUserId().equals(userId))
                .findFirst();
    }

}
