package in.sp.main;
import in.sp.beans.student;

import org.hibernate.Session;
import org.hibernate.Transaction;
import in.sp.resources.hibernateutil;

public class App 
{
    public static void main(String[] args) 
    {
                 
        Session session = null;
        Transaction tx = null;

        try 
        {
            session = hibernateutil.getSessionFactory().openSession();
            tx = session.beginTransaction();
            
            //first get all the values according to 101
           student std=session.get(student.class, 101);
            std.setStdname("ranjan");   //we update only the city
            
               session.update(std);
               
              // session.delete(std); ----->delete the row
               
                       
            tx.commit();
            System.out.println("Data updated successfully");
        }
        catch (Exception e) 
        {
            if (tx != null) tx.rollback();
            System.out.println("Failed");
        } 
        finally
        {
            if (session != null) session.close();
            hibernateutil.getSessionFactory().close();
        }
    }
}
