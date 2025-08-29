package com.matheusalpe.spring_events.logic.listener;

import com.matheusalpe.spring_events.logic.model.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class JobListener {

    private static final Logger logger = LoggerFactory.getLogger(JobListener.class);

    @EventListener
    public void handleJob(Job job) {
        logger.info("[job] Received event: {}", job);
    }

    @EventListener
    public void processJobId(String jobId) {
        logger.info("[jobId] Received id: {}", jobId);
        simulateProcessing(2000);
        logger.info("[jobId] Processing completed for id: {}", jobId);
    }

    @Async // this method will run asynchronously running on another thread
    @EventListener
    public void asyncProcessJobId(String jobId) {
        logger.info("[async-jobId] Received id: {}", jobId);
        simulateProcessing(3000);
        logger.info("[async-jobId] Processing completed for id: {}", jobId);
    }

    private void simulateProcessing(long millis) {
        try {
            logger.info("[simulateProcessing] Started processing for {} ms on thread {}", millis,
                    Thread.currentThread().getName());
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
