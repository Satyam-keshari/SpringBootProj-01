package com.sk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.sk.model.Employee;
import com.sk.service.IEmployeeMgmtService;

@Controller("payroll")
public class PayrollOperationsContoller
{
	
	public PayrollOperationsContoller() {
      System.out.println("PayrollOperationsContoller.PayrollOperationsContoller()");
	}

	@Autowired
	private IEmployeeMgmtService service;
	
	public List<Employee> showAllEmployeeByDesgs(String desg1,String desg2,String desg3) throws Exception
	{
		//use service
		List<Employee> list = service.fetchAllEmployeesByDesgs(desg1, desg2, desg3);
		return list;
		
		
		
	}
	

}
