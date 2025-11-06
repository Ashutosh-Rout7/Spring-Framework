package in.sp.main;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
public class App 
{
    public static void main( String[] args )
    {
    	EntityManagerFactory emf=Persistence.createEntityManagerFactory("biki-persistance");
    	EntityManager em= emf.createEntityManager();

      EntityTransaction et=em.getTransaction();
         
    	
    	try 
    	{
    		et.begin();
    		
    		//updation:
    		//String jpql_query="update student s set s.marks=:newmarks where s.id=:stdid";
    		
    		String jpql_query="delete from student s where s.id=:stdid";
    		
    		Query query= em.createQuery(jpql_query);
    		  //query.setParameter("newmarks", 66.6f);
    		  query.setParameter("stdid", 2);
    		 
    	 int count=query.executeUpdate();
    	 if(count>0)
    	 {
    		 et.commit();
    		 System.out.println("updated");
    	 }
    	 else
    	 {
    		 et.rollback();
    		 System.out.println("failed");
    	 }
    	 
		} 
    	catch (Exception e) 
    	{
			e.printStackTrace();
			et.rollback();
			System.out.println("failed");
		}
    finally 
    {
		emf.close();
		em.close();
	}
    	 
   
    }
}
