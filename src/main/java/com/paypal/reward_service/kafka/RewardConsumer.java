package com.paypal.reward_service.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.paypal.commonlib.dto.TransactionEvent;
import com.paypal.reward_service.entity.Reward;
import com.paypal.reward_service.repository.RewardRepository;
import com.paypal.reward_service.service.IRewardService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@AllArgsConstructor
@Slf4j
public class RewardConsumer {
    private final RewardRepository rewardRepository;
    private final IRewardService rewardService;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "transaction-topic",groupId = "reward-group")
    public void listener(TransactionEvent transactionEvent){
        try{
            if(rewardService.existsByTransactionId(transactionEvent.getId())){
                log.info("Reward already exists for transaction:"+transactionEvent.getId());
            }else{
                Reward reward = new Reward();
                reward.setUserId(transactionEvent.getSenderId());
                reward.setPoints(transactionEvent.getAmount()*100);
                reward.setSentAt(LocalDateTime.now());
                reward.setTransactionId(transactionEvent.getId());
                rewardRepository.save(reward);
                log.info("Reward saved, "+reward);
            }
        }catch (Exception e){
            log.error("failed to process transaction for reward: "+transactionEvent.getId()+" Error msg: "+e.getMessage());
        }
    }


}
