package com.ecom.provider.accounts;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountsController {

    private final Map<String, Double> accounts = Map.of(
            "A100", 5000.54,
            "A200", 1000.15,
            "A300", 0.0
    );

    @GetMapping("/{accountId}/balance")
    public Double getBalance(@PathVariable String accountId) {
        if (accounts.containsKey(accountId)) {
            return accounts.get(accountId);
        } else{
            return 0.0;
        }
    }
}
