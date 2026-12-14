package com.ecom.consumer.transastionService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClientException;


@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final AccountsClient accountsClient;

    @PostMapping("/process")
    public String processTransaction(@RequestParam("accountId") String accountId, @RequestParam("amount") Double amount) {
        try{
            Double balance = accountsClient.getBalance(accountId);
            if (balance >= amount) {
                // Process the transaction
                return "Transaction approve $: " + amount + " from account:  " + accountId;
            } else {
                return "Transaction rejected. Insufficient balance.";
            }
        }catch (WebClientException e){
            return "An error occurred while processing the transaction.";
        }

    }

}
