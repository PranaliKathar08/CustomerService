package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.iservice.Iservice;
import com.example.demo.model.Customer;

@RestController
public class HomeController {
	
	@Autowired
	Iservice is ;
	 
	@PostMapping("/save")
	public String saveData(@RequestBody Customer c)
	
	{
		is.savedata(c);
		return "save data";
	}
	
	@GetMapping("/get")
	public List<Customer> retrive()
	{
		return is.getData();
		
	}
	
	@PutMapping("/update/{id}")
	public String dataUpdate(@PathVariable int id ,@RequestBody Customer cus)
	{
		
		Optional<Customer> ex =is.get(id);
		
		if(ex.isPresent())
		{
			Customer c = ex.get();
			c.setName(cus.getName());
			c.setGender(cus.getGender());
			c.setCity(cus.getCity());
			
			is.savedata(c);
			return "update successfully";
			
		}
		else
		{
			return "id not present";
		}
		
	}
	
	@DeleteMapping("/delete/{id}")
	public String  deleteData(@PathVariable int id)
	{
		
		 is.deleteData(id);
		 return "data delete successfully";
		
	}
	
	

}
