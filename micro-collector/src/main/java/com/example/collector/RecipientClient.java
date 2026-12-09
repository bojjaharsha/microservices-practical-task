package com.example.collector;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "micro-recipient", url = "${app.recipient.url}")
public interface RecipientClient {

    @GetMapping("/message")
    List<String> getMessages();
}
