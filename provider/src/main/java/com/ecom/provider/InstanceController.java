package com.ecom.provider;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class InstanceController {

    @Value("${server.port}")
    private String port;
    @GetMapping("/instance-info")
    public String getInstanceInfo(){
        log.info("Request received on Provider /instance-info"+port);
        return " new Instance running on port: " + port;
    }
}
