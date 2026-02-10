package com.example.Asynchronous_Processing_SpringBoot.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AsyncService {
    private static final Logger logger = LoggerFactory.getLogger(AsyncService.class);

    @Async("customExecutor")
    public void longRunningTest() throws InterruptedException {
        logger.info("Task started on thread "+Thread.currentThread().getName());

        TimeUnit.SECONDS.sleep(5);

        logger.info("Task Completed");
    }
}
