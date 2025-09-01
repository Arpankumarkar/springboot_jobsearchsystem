package com.jss.jobseekerservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jss.jobseekerservice.model.JobSeeker;

public interface JobSeekerRepository extends JpaRepository<JobSeeker, Long>{

}
