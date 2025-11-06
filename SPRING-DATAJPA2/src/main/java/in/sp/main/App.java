package in.sp.main;
import in.sp.entity.*;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.sp.resources.javaconfigfile;
import in.sp.service.studentservice;

public class App 
{
    public static void main(String[] args) 
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(javaconfigfile.class);
        studentservice stdserv= context.getBean(studentservice.class);
        
        
        //student std=stdserv.getstddetailsbyservice("ajit@gmail.com");         
           //print the details:
        // System.out.println(std.getId());
        // System.out.println(std.getName());
        // System.out.println(std.getMarks());
         
         
        	List<student> mystd=stdserv.getallstddetailsgreatermarks(50.0f);
        	for(student std:mystd)
        	{
        		 System.out.println(std.getId());
                 System.out.println(std.getName());
                 System.out.println(std.getMarks());
                 System.out.println(std.getEmail() );
                 
        		
        	}
        	
    }
}
