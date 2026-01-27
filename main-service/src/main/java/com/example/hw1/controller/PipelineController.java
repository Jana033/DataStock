package com.example.hw1.controller;

import com.example.hw1.service.PipelineService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PipelineController {

        private final PipelineService pipelineService;

        public PipelineController(PipelineService pipelineService) {
            this.pipelineService = pipelineService;
        }

        @GetMapping("/pipeline/run")
        public String runPipeline() {

            long start = System.currentTimeMillis();

            var saved = pipelineService.runPipeline(1, 1000, "USD");

            long end = System.currentTimeMillis();
            long durationMs = end - start;

            double durationSeconds = durationMs / 1000.0;

            return "Pipeline finished. Saved records: " + saved.size()
                    + ". Time: " + durationSeconds + " seconds.";
        }
    }

