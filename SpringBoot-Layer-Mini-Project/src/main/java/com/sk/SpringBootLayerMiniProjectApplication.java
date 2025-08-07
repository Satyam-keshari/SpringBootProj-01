package com.sk;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.sk.controller.PayrollOperationsContoller;
import com.sk.model.Employee;

@SpringBootApplication
public class SpringBootLayerMiniProjectApplication {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(SpringBootLayerMiniProjectApplication.class, args);
	
		//getController class obj ref
		PayrollOperationsContoller controller = ctx.getBean("payroll", PayrollOperationsContoller.class);
	
		// invoke business method
		try {
			List<Employee> list = controller.showAllEmployeeByDesgs("Clerk","Manager","Sales");
		
			// process the result
			list.forEach(emp->System.out.println(emp));
	
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
		((ConfigurableApplicationContext) ctx).close();
	
	
	
	
	
	
	
	
	
	}

}
