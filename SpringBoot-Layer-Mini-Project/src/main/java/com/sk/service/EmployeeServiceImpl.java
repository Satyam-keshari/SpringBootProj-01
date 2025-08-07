package com.sk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sk.dao.IEmployeeDAO;
import com.sk.model.Employee;

@Service("empService")
public class EmployeeServiceImpl implements IEmployeeMgmtService
{

	@Autowired
	private IEmployeeDAO empDAO;
	@Override
	public List<Employee> fetchAllEmployeesByDesgs(String desg1, String desg2, String desg3) throws Exception {

		// convert the desg into UpperCase 
		desg1=desg1.toUpperCase();
		desg2=desg2.toUpperCase();
		desg3=desg3.toUpperCase();
		
		// use DAO
		List<Employee> list = empDAO.getEmployeeByDesgs(desg1, desg2, desg3);
		//sort
		list.sort((t1,t2)->t1.getEno().compareTo(t2.getEno()));
		
		//calculate gross salary and net salary
		list.forEach(emp->{
			emp.setGrossSalary(emp.getSalary()+(emp.getSalary()*0.5));
			emp.setNetSalary(emp.getGrossSalary()-(emp.getGrossSalary()*0.2));
		});
		return list;
	}
	

}
