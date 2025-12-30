package com.paypal.reward_service.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.paypal.reward_service.repository.RewardRepository;
import com.paypal.reward_service.service.IRewardService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("paypal/api/reward/v1")
@AllArgsConstructor
public class RewardController {
    private final IRewardService rewardService;
    private final RewardRepository rewardRepository;
    private final ObjectMapper objectMapper;


    @GetMapping("/all")
    public ResponseEntity<?> getAllRewards(){
        return ResponseEntity.ok(rewardRepository.findAll());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getRewardsByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(rewardRepository.findByUserId(userId));
    }

}
