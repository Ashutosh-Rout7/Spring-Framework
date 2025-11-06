package in.sp.main;

import java.util.List;
import in.sp.entity.student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class App 
{
    public static void main( String[] args )
    {
    	EntityManagerFactory emf=Persistence.createEntityManagerFactory("biki-persistance");
    	EntityManager em= emf.createEntityManager();
    	
    	try 
    	{
    	/*	//now we use jpql here:		
        	String jpql_query="select s from student s";
        	
        	  //way-1)TypedQuery<student> query=em.createQuery(jpql_query,student.class);  
              //way-2) Query query=em.createQuery(jpql_query);
        	   
        	 */
    		
    		String jpql_query="select s from student s where s.id=:stdid";
    		TypedQuery<student> query=em.createQuery(jpql_query,student.class);		
    		   query.setParameter("stdid", 3);
    		   
    		   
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
			System.out.println("failed");
		}
    finally 
    {
		emf.close();
		em.close();
	}
    	 
   
    }
}
