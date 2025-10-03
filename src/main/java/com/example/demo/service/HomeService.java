package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.iservice.Iservice;
import com.example.demo.model.Customer;
import com.example.demo.repo.repo;

@Service
public class HomeService implements Iservice {
	
	@Autowired
	repo da;

	@Override
	public void savedata(Customer c) {
		
		da.save(c);
		
		
	}

	@Override
	public List<Customer> getData() {
		
		return (List<Customer>) da.findAll();
	}

	@Override
	public Optional<Customer> get(int id) {
		
		return da.findById(id);
	}

	@Override
	public void deleteData(int id) {
		da.deleteById(id);
		
	}

//	@Override
//	public Optional<Customer> getByid(int id) {
//		
//		 da.deleteById(id);
//		 return  ;
//	}

	
	
	
	
	

}
