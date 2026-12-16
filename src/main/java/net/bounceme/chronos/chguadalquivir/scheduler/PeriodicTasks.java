package net.bounceme.chronos.chguadalquivir.scheduler;

import java.util.Date;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
@EnableScheduling
public class PeriodicTasks {

	private JobOperator jobLauncher;

	private Job importJob;

	private Job importPluviometriaJob;

	public PeriodicTasks(JobOperator jobLauncher, @Qualifier("importJob") Job importJob,
			@Qualifier("importPluviometria") Job importPluviometriaJob) {
		this.jobLauncher = jobLauncher;
		this.importJob = importJob;
		this.importPluviometriaJob = importPluviometriaJob;
	}

	@Scheduled(cron = "${application.importJob.cron}")
	public void importJobTask() {
		executeJob(importJob);
	}

	@Scheduled(cron = "${application.importPluviometria.cron}")
	public void importPluviometriaTask() {
		executeJob(importPluviometriaJob);
	}

	/**
	 * @param job
	 */
	private void executeJob(Job job) {
		try {
			JobParametersBuilder builder = new JobParametersBuilder();
			builder.addDate("date", new Date());

			JobExecution result = jobLauncher.run(job, builder.toJobParameters());

			// Exit on failure
			if (ExitStatus.FAILED.equals(result.getExitStatus())) {
				log.error("{} failed!", job.getName());
			}

			if (ExitStatus.COMPLETED.equals(result.getExitStatus())) {
				log.info("{} completed", job.getName());
			}
		} catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
				| InvalidJobParametersException e) {
			log.error("ERROR:", e);
		}
	}
}
