package com.matheusalpe.spring_events.logic.service;

import com.matheusalpe.spring_events.logic.model.Job;

import java.lang.reflect.Type;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    private static final Logger logger = LoggerFactory.getLogger(JobService.class);

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    public Job publish(String eventType, String payload) {
        logger.info("Publishing event of type: {} with payload: {}", eventType, payload);

        Job job = new Job(eventType, payload);
        eventPublisher.publishEvent(job);

        logger.info("Job registration completed: {}", job.getId());
        return job;
    }

    public void process(String jobId) {
        logger.info("Processing job with ID: {}", jobId);
        eventPublisher.publishEvent(jobId);
    }
}
