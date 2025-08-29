package com.matheusalpe.spring_events.logic.listener;

import com.matheusalpe.spring_events.logic.model.Job;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class JobListener {

    private static final Logger log = LoggerFactory.getLogger(JobListener.class);

    @EventListener
    public void handleJob(Job job) {
        log.info("[job] Received event: {}", job);
        // Additional processing logic can be added here
    }

    @EventListener
    public void processJobId(String jobId) {
        log.info("[jobId] Received id: {}", jobId);
        simulateProcessing(2000);
        log.info("[jobId] Processing completed for id: {}", jobId);
        // Additional processing logic can be added here
    }

    private void simulateProcessing(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
