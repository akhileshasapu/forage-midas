package com.jpmc.midascore.conduit;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.TransactionRepository;
import com.jpmc.midascore.repository.UserRepository;
import com.jpmc.midascore.service.IncentiveService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class DatabaseConduit {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final IncentiveService incentiveService;

    public DatabaseConduit(UserRepository userRepository,
                           TransactionRepository transactionRepository,
                           IncentiveService incentiveService) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
        this.incentiveService = incentiveService;
    }

    @Transactional
    public void processTransaction(TransactionRecord transaction) {
        Optional<UserRecord> senderOpt = userRepository.findById(transaction.getSender().getId());
        Optional<UserRecord> recipientOpt = userRepository.findById(transaction.getRecipient().getId());
        if (senderOpt.isEmpty() || recipientOpt.isEmpty()) return;

        UserRecord sender = senderOpt.get();
        UserRecord recipient = recipientOpt.get();

        if (sender.getBalance() < transaction.getAmount()) return;

        sender.setBalance(sender.getBalance() - transaction.getAmount());
        recipient.setBalance(recipient.getBalance() + transaction.getAmount());

        try {
            var incentive = incentiveService.getIncentive(transaction);
            double incentiveAmount = incentive.getAmount();
            transaction.setIncentive(incentiveAmount);
            recipient.setBalance(recipient.getBalance() + incentiveAmount);
            System.out.println("Incentive received: " + incentiveAmount);
        } catch (Exception e) {
            System.out.println("Failed to fetch incentive: " + e.getMessage());
        }

        userRepository.save(sender);
        userRepository.save(recipient);
        transactionRepository.save(transaction);
    }
}
