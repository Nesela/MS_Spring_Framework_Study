package backend.springboot.springboot11.controller;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batch")
public class BatchController {

    private final JobOperator jobOperator;
    private final Job memberJob;

    public BatchController(JobOperator jobOperator, Job memberJob) {
        this.jobOperator =jobOperator;
        this.memberJob = memberJob;
    }

    @GetMapping("/run")
    public String batchRun() throws JobInstanceAlreadyCompleteException, InvalidJobParametersException, JobExecutionAlreadyRunningException, JobRestartException {
        JobParameters parameters = new JobParametersBuilder().addLong("run.id", System.currentTimeMillis()).toJobParameters();
        JobExecution execution = jobOperator.start(memberJob, parameters);
        return "batch 실행 완료 : " + execution.getId() + " : " + execution.getStatus();
    }

}
