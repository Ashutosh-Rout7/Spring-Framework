package in.sp.main;

import java.util.List;

import in.sp.entity.student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class App 
{
    public static void main(String[] args)
    {

    EntityManagerFactory emf= Persistence.createEntityManagerFactory("biki-persistance");
    EntityManager em=emf.createEntityManager();
    
    try 
    {
    	String native_sql_query="select * from student";
    	Query query=em.createNativeQuery(native_sql_query,student.class);
    	List<student> std_list= query.getResultList();
    	  for(student std:std_list)
    	  {
    		  System.out.println(std.getName());
    		  System.out.println(std.getEmail());
    		  System.out.println(std.getMarks());
    	  }  	
	} 
    catch (Exception e) 
    {
		e.printStackTrace();
	}
    finally {
		emf.close();
		em.close();
	}
    }
}
