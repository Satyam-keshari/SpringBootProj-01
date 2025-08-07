package com.sk.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sk.model.Employee;

@Repository("empDAO")
public class EmployeeDAOImpl implements IEmployeeDAO
{

	@Autowired
	private DataSource ds;

	private static final String GET_EMPS_QUERY =
	    "SELECT EMPNO, ENAME, JOB, SAL, DEPTNO FROM EMPLOYEE WHERE JOB IN (?, ?, ?) ORDER BY JOB";

	@Override
	public List<Employee> getEmployeeByDesgs(String desg1, String desg2, String desg3) throws Exception {
	    List<Employee> list = new ArrayList<>();

	    try (Connection con = ds.getConnection();
	         PreparedStatement ps = con.prepareStatement(GET_EMPS_QUERY)) {

	        ps.setString(1, desg1);
	        ps.setString(2, desg2);
	        ps.setString(3, desg3);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Employee emp = new Employee();
	                emp.setEno(rs.getInt(1));
	                emp.setEname(rs.getString(2));
	                emp.setJob(rs.getString(3));
	                emp.setSalary(rs.getDouble(4));
	                emp.setDeptno(rs.getInt(5));
	                list.add(emp);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        throw e;
	    }

	    return list;
	}

}
