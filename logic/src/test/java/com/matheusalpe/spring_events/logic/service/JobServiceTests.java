package com.matheusalpe.spring_events.logic.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.context.ApplicationEventPublisher;

class JobServiceTests {

    private JobService jobService;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        jobService = new JobService();
        // Use reflection to set the private field
        try {
            var field = JobService.class.getDeclaredField("eventPublisher");
            field.setAccessible(true);
            field.set(jobService, eventPublisher);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testProcessEvent() {
        String jobId = UUID.randomUUID().toString();

        assertDoesNotThrow(() -> {
            jobService.process(jobId);
        });

        // Verify that the event publisher was called with any Job object
        verify(eventPublisher).publishEvent(any(Object.class));
    }

    @Test
    void testPublishEvent() {
        // This is a simple test - in a real scenario you might want to verify
        // that the event was actually published
        assertDoesNotThrow(() -> {
            jobService.publish("TEST_EVENT", "test payload");
        });

        // Verify that the event publisher was called with any Job object
        verify(eventPublisher).publishEvent(any(Object.class));
    }
}
