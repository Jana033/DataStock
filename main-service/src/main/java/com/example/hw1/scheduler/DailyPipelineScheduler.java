package com.example.hw1.scheduler;

import com.example.hw1.service.PipelineService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DailyPipelineScheduler {

    private final PipelineService pipelineService;

    public DailyPipelineScheduler(PipelineService pipelineService) {
        this.pipelineService = pipelineService;
    }

    @Scheduled(cron = "0 0 2 * * *")
    public void runDailyPipeline() {

        pipelineService.runPipeline(
                1,
                1000,
                "USD"
        );
    }
}
