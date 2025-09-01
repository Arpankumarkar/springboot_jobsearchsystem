package com.jss.jobseekerservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jss.jobseekerservice.model.BasketItem;
import java.util.List;


public interface BasketRepository extends JpaRepository<BasketItem, Long>{
	
	List<BasketItem> findBySeekerId(Long seekerId);
}
