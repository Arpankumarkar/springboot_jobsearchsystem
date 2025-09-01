package com.jss.jobseekerservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jss.jobseekerservice.model.BasketItem;
import com.jss.jobseekerservice.model.JobSeeker;
import com.jss.jobseekerservice.repo.BasketRepository;
import com.jss.jobseekerservice.repo.JobSeekerRepository;

@RestController
@RequestMapping("/jobseekers")
public class JobSeekerController {
	
	@Autowired
	private JobSeekerRepository repo;
	
	@Autowired
	private BasketRepository basketRepo;

	@PostMapping
	public JobSeeker create(@RequestBody JobSeeker s) {
		return repo.save(s);
		
	}
	
	@GetMapping("/{id}")
	public JobSeeker get(@PathVariable Long id) {
		
		return repo.findById(id).orElse(null);
	}
	
	@PostMapping("/{id}/basket/{jobId}")
	public BasketItem addToBasket(@PathVariable Long id, @PathVariable Long jobId) {
		
		BasketItem b = new BasketItem();
		b.setSeekerId(id);
		b.setJobId(jobId);
		
		return basketRepo.save(b);
		
	}
	
	@GetMapping("/{id}/basket")
	public List<BasketItem> getBasket(@PathVariable Long id){
		
		
		return basketRepo.findBySeekerId(id);
		
	}
	
	/*
	 * @DeleteMapping("/{id}/basket/{jobId}") public void
	 * removeFromBasket(@PathVariable Long id,@PathVariable Long jobId) {
	 * 
	 * basketRepo.deleteBySeekerIdAndJobId(id, jobId); }
	 */
		
}
