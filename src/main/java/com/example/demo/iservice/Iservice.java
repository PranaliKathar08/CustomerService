package com.example.demo.iservice;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Customer;

public interface Iservice {

	void savedata(Customer c);

	List<Customer> getData();

	Optional<Customer> get(int id);

	void deleteData(int id);

	//Optional<Customer> getByid(int id);

	
	

}
