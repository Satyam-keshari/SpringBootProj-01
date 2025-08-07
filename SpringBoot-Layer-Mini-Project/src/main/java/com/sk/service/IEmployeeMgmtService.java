package com.sk.service;

import java.util.List;

import com.sk.model.Employee;

public interface IEmployeeMgmtService 
{
	public List<Employee> fetchAllEmployeesByDesgs(String desg1,String desg2,String desg3) throws Exception;

}
