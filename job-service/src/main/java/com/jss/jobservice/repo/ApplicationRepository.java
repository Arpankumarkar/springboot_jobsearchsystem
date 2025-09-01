package com.jss.jobservice.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jss.jobservice.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long>{

	List<Application> findByJobId(Long jobId);
    List<Application> findBySeekerId(Long seekerId);
}
