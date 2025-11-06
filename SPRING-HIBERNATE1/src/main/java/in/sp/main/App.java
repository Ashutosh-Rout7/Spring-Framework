package in.sp.main;
import in.sp.beans.student;
import in.sp.dao.studentdao; // ✅ Use interface, not impl
import in.sp.resources.javaconfigfile;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(javaconfigfile.class);

		// ✅ Get the bean using the interface
		studentdao dao = context.getBean(studentdao.class);

		student std = new student();
		std.setId(1);
		std.setName("Ashutosh");
		std.setRollno(101);
		std.setCity("Cuttack");

		dao.addstddetails(std);
	}
}
