package com.jpmc.midascore.service;

import com.jpmc.midascore.dto.IncentiveResponse;
import com.jpmc.midascore.entity.TransactionRecord;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IncentiveService {

    private final RestTemplate restTemplate;

    public IncentiveService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Call the external Incentive API
    public IncentiveResponse getIncentive(TransactionRecord transaction) {
        String url = "http://localhost:8081/incentives"; // replace with actual API URL
        // send transaction object and get response
        return restTemplate.postForObject(url, transaction, IncentiveResponse.class);
    }
}
