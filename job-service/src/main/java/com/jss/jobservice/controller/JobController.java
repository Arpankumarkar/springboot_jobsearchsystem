package com.jss.jobservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jss.jobservice.model.Application;
import com.jss.jobservice.model.Job;
import com.jss.jobservice.repo.ApplicationRepository;
import com.jss.jobservice.repo.JobRepository;

@RestController
@RequestMapping("/jobs")
public class JobController {
	
	@Autowired
	private JobRepository jobRepo;
	
	@Autowired
	private ApplicationRepository appRepo;
	
	public ResponseEntity<Job> createJob(@RequestBody Job j){
		
		j.setStatus("OPEN");
		return ResponseEntity.ok(jobRepo.save(j));
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Job> updateJob(@PathVariable Long id,@RequestBody Job j){
	
		return jobRepo.findById(id).map(existing -> {
			existing.setTitle(j.getTitle());
			existing.setContactEmail(j.getContactEmail());
			existing.setDescription(j.getDescription());
			existing.setEmployerId(j.getEmployerId());
			existing.setExperience(j.getExperience());
			existing.setNoticePeriod(j.getNoticePeriod());
			existing.setLocation(j.getLocation());
			existing.setStatus(j.getStatus());
			existing.setSalary(j.getSalary());
			
			return ResponseEntity.ok(jobRepo.save(existing));
		}).orElse(ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteJob(@PathVariable Long id){
		
		if(!jobRepo.existsById(id))
			return ResponseEntity.notFound().build();
		jobRepo.deleteById(id);
		return ResponseEntity.ok().build();
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Job> getJob(@PathVariable Long id){
		
		return jobRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping
	public List<Job> searchJobs(@RequestParam(value= "q", required =false) String q,@RequestParam (value= "location", required = false) String location){
		
		if(q!= null)
			return jobRepo.findByTitleContainingIgnoreCase(q);
		if(location != null)
			return jobRepo.findByLocationContainingIgnoreCase(location);
		return jobRepo.findAll();
		
	}
	
	@PostMapping("/{jobId}/apply")
	public ResponseEntity<Application> apply(@PathVariable Long jobId, @RequestParam Long seekerId){
		
		Application a = new Application();
		a.setJobId(jobId);
		a.setSeekerId(seekerId);
		a.setStatus("APPLIED");
		return ResponseEntity.ok(appRepo.save(a));
		
	}
	
	@GetMapping("/{jobId}/applications")
	public List<Application> getApplications(@PathVariable Long jobId){
		return appRepo.findByJobId(jobId);
		
	}	

}
