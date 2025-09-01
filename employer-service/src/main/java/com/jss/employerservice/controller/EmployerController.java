package com.jss.employerservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jss.employerservice.model.Employer;
import com.jss.employerservice.repo.EmployerRepository;

@RestController
@RequestMapping("/employers")
public class EmployerController {

	@Autowired
	private EmployerRepository repo;
	
	@PostMapping
	public Employer create(@RequestBody Employer e) {
		return repo.save(e);
	}
	
	@GetMapping("/{id}")
	public Employer get(@PathVariable Long id) {
		return repo.findById(id).orElse(null);
	}
	
	@GetMapping
	public List<Employer> list(){
		
		return repo.findAll();
	}
	
	@GetMapping("/search-jobseekers")
	public String searchBySkill(String skill) {
		return "This would return job seeker matching '" + skill + "'(feign client call)";
	}
	
		
}
