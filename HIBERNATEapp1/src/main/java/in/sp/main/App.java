 package in.sp.main;
import in.sp.beans.employee;

import org.hibernate.Session;
import org.hibernate.Transaction;
import in.sp.resources.HibernateUtil;

public class App {
    public static void main(String[] args) {
        employee emp = new employee();
        emp.setEmpid(101);  
        emp.setEmpname("Rahul");
        emp.setEmpdept("Java Developer");
        emp.setEmpcity("Odisha");

        Session session = null;
        Transaction tx = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            session.persist(emp);    //we also use save() methodz
            tx.commit();
            System.out.println("✅ Data inserted successfully");
        }
        catch (Exception e) 
        {
            if (tx != null) tx.rollback();
            System.out.println("❌ Failed: " + e.getMessage());
        } 
        finally
        {
            if (session != null) session.close();
            HibernateUtil.getSessionFactory().close();
        }
    }
}
