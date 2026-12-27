package net.bounceme.chronos.chguadalquivir.listener;

import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AbstractListener implements JobExecutionListener {

	private Long startTime;

	@Override
	public void beforeJob(JobExecution jobExecution) {
		initializeConfig(jobExecution);
		
		log.info("JOBLISTENER: Se va a ejecutar el Job con ID: {}", jobExecution.getId());
		startTime = System.currentTimeMillis();
	}

	@Override
	public void afterJob(JobExecution jobExecution) {
		Long duration = System.currentTimeMillis() - startTime;
		updateStatus(jobExecution);
		log.info("JOBLISTENER: Se ha terminado de ejecutar el Job con ID: {}, ha tardado {} ms",
				jobExecution.getId(), duration);
	}
	
	protected abstract void initializeConfig(JobExecution jobExecution);
	
	protected abstract void updateStatus(JobExecution jobExecution);
}
