package in.sp.main;
import in.sp.dao.studentdao;
import in.sp.entity.student;
import in.sp.resources.javaconfigfile;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class App
{
    public static void main(String[] args)
    {
    	student std=new student();
    	 std.setId(100);
    	 std.setName("bikash");
    	 std.setRollno(23);
    	 std.setMarks(500);
    	
      ApplicationContext context=new AnnotationConfigApplicationContext(javaconfigfile.class);
        
         studentdao dao=(studentdao)context.getBean("daoobj");
          // dao.searchstudent(101);
      
         dao.insertstudent(std);
          
            
      
    }
}
