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
        EntityTransaction tx = em.getTransaction();

        student std = new student();
        std.setId(3);
        std.setName("ayaush");
        std.setEmail("ayush@gmail.com");
        std.setMarks(70);

        try 
        {
            tx.begin();
            em.persist(std);
            tx.commit();
            System.out.println("Success");
        } 
        catch (Exception e)
        {
            e.printStackTrace();
            if (tx != null && tx.isActive()) tx.rollback();
            System.out.println("Failed");
        }
        finally 
        {
            em.close();
            emf.close();
        }
    }
}
