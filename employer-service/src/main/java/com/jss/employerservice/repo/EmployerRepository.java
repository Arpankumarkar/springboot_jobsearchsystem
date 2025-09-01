package com.jss.employerservice.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jss.employerservice.model.Employer;

public interface EmployerRepository extends JpaRepository<Employer,Long>{

	Optional<Employer> findByEmail(String email);
}
