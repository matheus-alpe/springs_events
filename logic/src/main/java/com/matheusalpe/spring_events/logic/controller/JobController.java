package com.matheusalpe.spring_events.logic.controller;

import com.matheusalpe.spring_events.logic.model.Job;
import com.matheusalpe.spring_events.logic.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/jobs")
public class JobController {
    @Autowired
    private JobService jobService;

    @PostMapping("/publish")
    public ResponseEntity<Job> publishJob(@RequestParam String type, @RequestParam String payload) {
        Job job = jobService.publish(type, payload);
        jobService.process(job.getId());
        return ResponseEntity.ok(job);
    }
}
