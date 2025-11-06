package in.sp.main;

import in.sp.entity.student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) 
    {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("biki-persistance");
        
        EntityManager em = emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        
        try 
        {
        	//retrieve:(no need transaction)
        	
         /*student std= em.find(student.class, 1);
            System.out.println("student details:");
            
            System.out.println(std.getName());
            System.out.println(std.getEmail());
            System.out.println(std.getMarks());
          */
        	//updation:
        /*	et.begin();
        	
        	student std=em.find(student.class, 1);
        	  std.setMarks(70);
        	  
        	  et.commit();
        	  System.out.println("success");
        	  
        	*/
        	//deletion:
        	et.begin();
        	student std=em.find(student.class, 1);
        	
        	  em.remove(std);
        	
        	 et.commit();
       	  System.out.println("success");
        	  
        } 
        catch (Exception e)
        {
            e.printStackTrace();         
            System.out.println("Failed");
            et.rollback();
        }
        finally 
        {
            em.close();
            emf.close();
        }
    }
}
