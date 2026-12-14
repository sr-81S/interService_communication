package com.ecom.consumer.transastionService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;


@HttpExchange("/accounts")
public interface AccountsClient {
    @GetExchange("/{accountId}/balance")
    Double getBalance(@PathVariable("accountId") String accountId);
}
