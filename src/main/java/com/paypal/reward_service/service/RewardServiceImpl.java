package com.paypal.reward_service.service;

import com.paypal.reward_service.entity.Reward;
import com.paypal.reward_service.repository.RewardRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RewardServiceImpl implements IRewardService{
    private final RewardRepository rewardRepository;
    @Override
    public List<Reward> getAllRewards(Long userId) {
        return rewardRepository.findByUserId(userId);

    }

    @Override
    public boolean existsByTransactionId(Long transactionId) {
        return rewardRepository.existsByTransactionId(transactionId);
    }
}
