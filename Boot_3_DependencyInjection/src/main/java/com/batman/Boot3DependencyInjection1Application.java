package com.batman;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.batman.controller.IController;
import com.batman.vo.EmployeeVO;


@SpringBootApplication
public class Boot3DependencyInjection1Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Boot3DependencyInjection1Application.class, args);
		IController bean = context.getBean(IController.class);
		String ename = null, eage = null, eaddress = null;
		int choice = 0;
		Scanner scanner = new Scanner(System.in);
		try {
			while (true) {
				System.out.println("1. CREATE");
				System.out.println("2. READ");
				System.out.println("3. READALLRECORDS");
				System.out.println("4. UPDATERECORD");
				System.out.println("5. DELETERECORD");
				System.out.println("6. EXIT");
				System.out.print("Enter ur choice:: ");
				choice = scanner.nextInt();
				switch (choice) {
				case 1:
					System.out.print("Enter the EmployeeName :: ");
					ename = scanner.next();

					System.out.print("Enter the EmployeeAge :: ");
					eage = scanner.next();

					System.out.print("Enter the EmployeeAddress :: ");
					eaddress = scanner.next();
					EmployeeVO employeeVO = new EmployeeVO();
					employeeVO.setEname(ename);
					employeeVO.setEloc(eaddress);
					employeeVO.setEage(eage);

					System.out.println(bean.save(employeeVO));
					break;
				case 3:
					List<EmployeeVO> employees = bean.findAllEmployees();
					employees.forEach(System.out::println);
					break;
				case 6:
					System.out.println("Thank you");
					System.exit(0);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			( (ConfigurableApplicationContext) context).close();
			scanner.close();
		}
	}

}
