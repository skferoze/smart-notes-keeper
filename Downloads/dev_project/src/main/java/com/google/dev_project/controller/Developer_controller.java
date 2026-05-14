package com.google.dev_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.google.dev_project.Developer.developer_mgt;
import com.google.dev_project.Service.Developer_service;

@RestController
public class Developer_controller {

	@Autowired
	Developer_service dev_service;
	
	@PostMapping("/insert")
	public developer_mgt save_dev(@RequestBody developer_mgt dev) {
		return dev_service.save(dev);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteDev(@PathVariable int id) {
		return dev_service.delete(id);
	}
	@GetMapping("/sleep")
	public String DoTask() {
		return dev_service.Task();
	}
	@PutMapping("/update/{id}")
	public developer_mgt update(@PathVariable int id, @RequestBody developer_mgt dev_mgt) {
		return dev_service.UpdateDev(id,dev_mgt);
	}
}
