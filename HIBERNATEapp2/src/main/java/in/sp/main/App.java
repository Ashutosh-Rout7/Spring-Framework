package in.sp.main;
import in.sp.beans.student;

import org.hibernate.Session;
import in.sp.resources.hibernateutil;

public class App {
    public static void main(String[] args)
    {
      //no need to apply transaction concept in retrive case:
        Session session = null;
        
        try
        {
            session = hibernateutil.getSessionFactory().openSession();
             
          // student std= session.get(student.class, 101);
           // student std=(student)session.get("in.sp.beans.student", 101);
           
            student std= session.load(student.class, 101);
            
             System.out.println("stdudent name :"+std.getStdname());
             System.out.println("student college: "+std.getStdcollege());
                          
            System.out.println("Data get successfully");
        }
        catch (Exception e) 
        {
           
            System.out.println("Failed");
            System.out.println(e);
        } 
        finally
        {
            if (session != null) session.close();
            hibernateutil.getSessionFactory().close();
        }
    }
}