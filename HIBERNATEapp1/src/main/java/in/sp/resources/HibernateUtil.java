package in.sp.resources;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import in.sp.beans.employee;

public class HibernateUtil 
{

    private static SessionFactory factory;

    static {
        try {
            Configuration cfg = new Configuration();

            cfg.addAnnotatedClass(employee.class);

            // ✅ Make sure the database `hibernate_demo` exists
            cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
            cfg.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/hibernate_demo");
            cfg.setProperty("hibernate.connection.username", "root");
            cfg.setProperty("hibernate.connection.password", "wj28@krhpsalu");

            cfg.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
            cfg.setProperty("hibernate.hbm2ddl.auto", "update");  // 'insert' is invalid
            cfg.setProperty("hibernate.show_sql", "true");

            factory = cfg.buildSessionFactory();
        } 
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public static SessionFactory getSessionFactory() 
    {
        return factory;
    }
}
