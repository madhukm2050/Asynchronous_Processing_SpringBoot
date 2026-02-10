package com.example.Asynchronous_Processing_SpringBoot.controller;

import com.example.Asynchronous_Processing_SpringBoot.service.AsyncService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AsyncController {
    private final AsyncService asyncService;

    public AsyncController(AsyncService asyncService) {
        this.asyncService = asyncService;
    }

    @RequestMapping("/run-async")
    public String runAsyncTask() throws InterruptedException{
        asyncService.longRunningTest();
        return "Request received. Task running in background";
    }
}
