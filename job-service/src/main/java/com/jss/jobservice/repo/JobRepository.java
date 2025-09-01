package com.jss.jobservice.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jss.jobservice.model.Job;

public interface JobRepository extends JpaRepository<Job, Long>{

	List<Job> findByEmployerId(Long employerId);
	List<Job> findByLocationContainingIgnoreCase(String Location);
	List<Job> findByTitleContainingIgnoreCase(String title);
}
