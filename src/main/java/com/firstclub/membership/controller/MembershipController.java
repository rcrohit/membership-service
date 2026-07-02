package com.firstclub.membership.controller;

import com.firstclub.membership.dto.request.SubscribeRequest;
import com.firstclub.membership.dto.response.ApiResponse;
import com.firstclub.membership.dto.response.MembershipResponse;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.service.MembershipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/memberships")
@RequiredArgsConstructor
public class MembershipController {

    private final MembershipService membershipService;

    private final MembershipPlanRepository planRepository;

    private final MembershipTierRepository tierRepository;

    /**
     * Get all available plans
     */
    @GetMapping("/plans")
    public ResponseEntity<ApiResponse<List<MembershipPlan>>> getPlans() {

        return ResponseEntity.ok(
                ApiResponse.<List<MembershipPlan>>builder()
                        .success(true)
                        .message("Plans fetched successfully")
                        .data(planRepository.findAll())
                        .build());

    }

    /**
     * Get all available tiers
     */
    @GetMapping("/tiers")
    public ResponseEntity<ApiResponse<List<MembershipTier>>> getTiers() {

        return ResponseEntity.ok(
                ApiResponse.<List<MembershipTier>>builder()
                        .success(true)
                        .message("Tiers fetched successfully")
                        .data(tierRepository.findAll())
                        .build());

    }

    /**
     * Subscribe
     */
    @PostMapping("/subscriptions")
    public ResponseEntity<ApiResponse<MembershipResponse>> subscribe(
            @Valid @RequestBody SubscribeRequest request) {

        MembershipResponse response =
                membershipService.subscribe(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<MembershipResponse>builder()
                        .success(true)
                        .message("Subscription created successfully")
                        .data(response)
                        .build());

    }

    /**
     * Upgrade Tier
     */
    @PutMapping("/subscriptions/{subscriptionId}/upgrade")
    public ResponseEntity<ApiResponse<MembershipResponse>> upgrade(
            @PathVariable Long subscriptionId) {

        MembershipResponse response =
                membershipService.upgrade(subscriptionId);

        return ResponseEntity.ok(
                ApiResponse.<MembershipResponse>builder()
                        .success(true)
                        .message("Membership upgraded successfully")
                        .data(response)
                        .build());

    }

    /**
     * Downgrade Tier
     */
    @PutMapping("/subscriptions/{subscriptionId}/downgrade")
    public ResponseEntity<ApiResponse<MembershipResponse>> downgrade(
            @PathVariable Long subscriptionId) {

        MembershipResponse response =
                membershipService.downgrade(subscriptionId);

        return ResponseEntity.ok(
                ApiResponse.<MembershipResponse>builder()
                        .success(true)
                        .message("Membership downgraded successfully")
                        .data(response)
                        .build());

    }

    /**
     * Cancel Membership
     */
    @DeleteMapping("/subscriptions/{subscriptionId}")
    public ResponseEntity<ApiResponse<Void>> cancel(
            @PathVariable Long subscriptionId) {

        membershipService.cancel(subscriptionId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Membership cancelled successfully")
                        .build());

    }

    /**
     * Current Membership
     */
    @GetMapping("/subscriptions/user/{userId}")
    public ResponseEntity<ApiResponse<MembershipResponse>> getMembership(
            @PathVariable Long userId) {

        MembershipResponse response =
                membershipService.getMembership(userId);

        return ResponseEntity.ok(
                ApiResponse.<MembershipResponse>builder()
                        .success(true)
                        .message("Membership fetched successfully")
                        .data(response)
                        .build());

    }

}