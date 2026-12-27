package net.bounceme.chronos.chguadalquivir.services;

import java.util.List;

import org.springframework.batch.core.job.JobInstance;

import net.bounceme.chronos.chguadalquivir.model.ExecutionResult;

public interface JobService {
	
	/**
	 * @param name
	 * @throws Exception
	 */
	ExecutionResult run(String name) throws Exception;
	
	/**
	 * @param name
	 * @return
	 * @throws Exception
	 */
	JobInstance getLastJobInstance(String name);
	
	/**
	 * @return
	 */
	List<String> getJobNames();
	
	/**
	 * @param name
	 * @return
	 */
	String getJobScheduling(String name);

	/**
	 * @return
	 */
	List<String> getAllJobs();
}
