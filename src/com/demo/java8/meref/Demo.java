package com.demo.java8.meref;

@FunctionalInterface
interface EmployeeAction {

	void execute(String name);
}

class EmployeeService {

	public void sendMail(String name) {
		System.out.println("welcoem mail sent to :" + name);
	}
}

public class Demo {

	public static void processMail(String name, EmployeeAction action) {
		System.out.println("praocesing mail :" + name);
		action.execute(name);
	}

	public static void main(String[] args) {

		EmployeeService service = new EmployeeService();

		// processMail("sathya");

//		EmployeeAction action=s->System.out.println(s);
//		action.execute("sathya");

		EmployeeAction actions = service::sendMail;
		processMail("soma", actions);
	}
}
