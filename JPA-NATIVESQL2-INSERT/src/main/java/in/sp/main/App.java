package in.sp.main;


import in.sp.entity.student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class App 
{
    public static void main(String[] args)
    {

    EntityManagerFactory emf= Persistence.createEntityManagerFactory("biki-persistance");
    EntityManager em=emf.createEntityManager();
    EntityTransaction et=em.getTransaction();
    
    try 
    {
    	et.begin();
    
    	/*String native_sql_query="insert into student(std_id,std_name,std_email,std_marks) values(:stdid,:stdname,:stdemail,:stdmarks)";
    	Query query=em.createNativeQuery(native_sql_query,student.class);
    	query.setParameter("stdid", 101);
    	query.setParameter("stdname", "rahul");
    	query.setParameter("stdemail", "rahul@gmail.com");
    	query.setParameter("stdmarks", 79);
    	*/
    	//for updation:
    	/*String native_sql_query="update student set std_marks=:stdnewmarks where std_id=:stdid";
    	Query query=em.createNativeQuery(native_sql_query,student.class);
    	query.setParameter("stdnewmarks", 500);
    	query.setParameter("stdid", 101);
    	*/
    	
    	//for deletion:
    	String native_sql_query="delete from student where std_id=:stdid;";
    	Query query=em.createNativeQuery(native_sql_query,student.class);
    	query.setParameter("stdid", 101);
    	  
    	
    	 int count= query.executeUpdate();
    	 if(count>0)
    	 {
    		 et.commit();
    		 System.out.println("inserted successfully");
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
	}
    finally {
		emf.close();
		em.close();
	}
    }
}
