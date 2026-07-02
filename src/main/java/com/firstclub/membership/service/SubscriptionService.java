package com.firstclub.membership.service;

import com.firstclub.membership.dto.request.SubscribeRequest;
import com.firstclub.membership.dto.response.MembershipResponse;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.entity.UserProfile;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.repository.SubscriptionRepository;
import com.firstclub.membership.repository.UserRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class SubscriptionService {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final TierEvaluationService tierEvaluationService;
    private final ApplicationEventPublisher publisher;

    private final ReentrantLock lock = new ReentrantLock();

    public SubscriptionService(
            MembershipPlanRepository planRepository,
            MembershipTierRepository tierRepository,
            SubscriptionRepository subscriptionRepository,
            UserRepository userRepository,
            TierEvaluationService tierEvaluationService,
            ApplicationEventPublisher publisher) {

        this.planRepository = planRepository;
        this.tierRepository = tierRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.tierEvaluationService = tierEvaluationService;
        this.publisher = publisher;
    }

    public MembershipResponse subscribe(SubscribeRequest request) {

        lock.lock();

        try {

            if (subscriptionRepository.findByUserId(request.userId()).isPresent()) {
                throw new RuntimeException("Active subscription already exists");
            }

            MembershipPlan plan =
                    planRepository.findById(request.planId())
                            .orElseThrow();

            UserProfile user =
                    userRepository.findById(request.userId())
                            .orElseThrow();

            MembershipTier tier =
                    tierRepository.findById(request.tierId())
                            .orElseThrow();

            LocalDate startDate = LocalDate.now();

            LocalDate expiry =
                    startDate.plusMonths(
                            plan.getDuration().getMonths());

            Subscription subscription =
                    Subscription.builder()
                            .userId(user.getId())
                            .plan(plan)
                            .tier(tier)
                            .startDate(startDate)
                            .expiryDate(expiry)
                            .status(SubscriptionStatus.ACTIVE)
                            .version(1L)
                            .build();

            subscriptionRepository.save(subscription);

            publisher.publishEvent(subscription);

            return map(subscription);

        } finally {
            lock.unlock();
        }
    }

    public MembershipResponse upgrade(Long subscriptionId) {

        Subscription subscription =
                subscriptionRepository.findById(subscriptionId)
                        .orElseThrow();

        UserProfile user =
                userRepository.findById(subscription.getUserId())
                        .orElseThrow();

        MembershipTier nextTier =
                tierEvaluationService.evaluateTier(
                        user,
                        tierRepository.findAll());

        subscription.setTier(nextTier);

        subscription.setVersion(
                subscription.getVersion() + 1);

        subscriptionRepository.save(subscription);

        return map(subscription);
    }

    public MembershipResponse downgrade(Long subscriptionId) {

        Subscription subscription =
                subscriptionRepository.findById(subscriptionId)
                        .orElseThrow();

        MembershipTier current = subscription.getTier();

        MembershipTier lower =
                tierRepository.findAll()
                        .stream()
                        .filter(t ->
                                t.getTierType().getPriority()
                                        < current.getTierType().getPriority())
                        .max((a, b) ->
                                Integer.compare(
                                        a.getTierType().getPriority(),
                                        b.getTierType().getPriority()))
                        .orElse(current);

        subscription.setTier(lower);

        subscriptionRepository.save(subscription);

        return map(subscription);
    }

    public void cancel(Long subscriptionId) {

        Subscription subscription =
                subscriptionRepository.findById(subscriptionId)
                        .orElseThrow();

        subscription.setStatus(SubscriptionStatus.CANCELLED);

        subscriptionRepository.save(subscription);

        publisher.publishEvent(subscription);

    }

    public MembershipResponse getMembership(Long userId) {

        Subscription subscription =
                subscriptionRepository.findByUserId(userId)
                        .orElseThrow();

        return map(subscription);

    }

    private MembershipResponse map(Subscription subscription) {

        return new MembershipResponse(
                subscription.getId(),
                subscription.getUserId(),
                subscription.getPlan().getName(),
                subscription.getTier().getTierType().name(),
                subscription.getPlan().getPrice(),
                subscription.getStartDate(),
                subscription.getExpiryDate(),
                subscription.getStatus().name()
        );
    }

}
