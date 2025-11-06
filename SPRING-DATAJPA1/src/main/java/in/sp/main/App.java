package in.sp.main;
import in.sp.entity.student;
import in.sp.resources.javaconfigfile;
import in.sp.service.studentService;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class App
{
	public static void main(String[] args) 
	{
		student std=new student();
		  std.setId(101);
		  std.setName("alok");
		  std.setRollno(12);
		  std.setMarks(55.77f);
		
		ApplicationContext context = new AnnotationConfigApplicationContext(javaconfigfile.class);
		studentService stdserv=context.getBean(studentService.class);
		 
		    stdserv.insertstddetailservice(std);
	
	}
}
