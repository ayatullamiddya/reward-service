package com.paypal.reward_service.service;

import com.paypal.reward_service.entity.Reward;

import java.util.List;

public interface IRewardService {
    List<Reward> getAllRewards(Long userId);

    boolean existsByTransactionId(Long transactionId);
}
