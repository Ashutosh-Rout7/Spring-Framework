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
    		//no need to transaction bcz namedqueries only use in case of select values:
    		//here we provide jpql uery inside student class:
    		TypedQuery<student> query1=em.createNamedQuery("getallstddetails", student.class);
    		List<student> std_list1= query1.getResultList();
    		 for(student std1:std_list1)
    		 {
    			 System.out.println(std1.getName());
    			 System.out.println(std1.getEmail());
    			 System.out.println(std1.getMarks());
    		 }
    		 
    		 
    		 //------------------------------------------------------------------
    		 
    		 TypedQuery<student> query2=em.createNamedQuery("getstddetailsbyid", student.class);
    		   query2.setParameter("stdid", 1);    //use positional parameter
    		  student std2= query2.getSingleResult();
    		   System.out.println("single name: "+std2.getName());
    		   System.out.println("single emmail:  "+std2.getEmail());
    		   System.out.println("single marks: "+std2.getMarks());	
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
