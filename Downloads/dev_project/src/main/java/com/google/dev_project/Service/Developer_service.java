package com.google.dev_project.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.google.dev_project.Developer.developer_mgt;
import com.google.dev_project.Repository.Dev_Repository;
import com.jsp.Boot_P1.entity.Employeeentity;

@Service
public class Developer_service {

	@Autowired
	Dev_Repository dev_repo;
	
	public developer_mgt save(developer_mgt dev_mgt) {
		return dev_repo.save(dev_mgt);
	}
	
	public String delete(int id ) {
		 dev_repo.deleteById(id);
		 return "developer details deleted succesfully";
	}
	
//	public developer_mgt update(int id, developer_mgt dev_mgt) {
//		Optional<developer_mgt> D =dev_repo.findById(id);
//		if (D.isPresent()) {
//			developer_mgt existingDev = D.get();
//			try{System.out.println("process started");
//			Thread.sleep(5000);
//			System.out.println("process end");
//			}
//			catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//			existingDev.setDev_name(updatedDev.getDev_name());
//			existingDev.setSalary(updatedDev.getsalary);
//			return dev_repo.save(existingDev);
//		}
//	}
	
	
	public developer_mgt UpdateDev(@PathVariable int id, @RequestBody developer_mgt m) {
		Optional<developer_mgt> d=dev_repo.findById(id);
		try {
			System.out.println("process strated");
			Thread.sleep(5000);
			System.out.println("process ended");
		}
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		if(d.isPresent()) {
			m.setId(id);
			return dev_repo.save(m);
		}
		else {
			return dev_repo.save(m);
		}
	}
	
	public String Task() {
		try {
			System.out.println("process started");
			 Thread.sleep(5000);
			 System.out.println("process completed");
		}
		catch (InterruptedException e) {
			e.printStackTrace();
		}
		return "process completed after 5 seconds";
	}
}
