package in.sp.resources;
import in.sp.dao.studentdaoimpl;

import java.util.Properties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import jakarta.persistence.EntityManagerFactory;
@EnableTransactionManagement
@Configuration
public class javaconfigfile 
{
	@Bean
	public DriverManagerDataSource getdata()
	{
		DriverManagerDataSource ds=new DriverManagerDataSource();
		 ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		 ds.setUrl("jdbc:mysql://localhost:3306/jpa_db");
		 ds.setUsername("root");
		 ds.setPassword("wj28@krhpsalu");
		return ds;
		
	}
	@Bean
	public LocalContainerEntityManagerFactoryBean getfactbean()
	{
		LocalContainerEntityManagerFactoryBean factbean=new LocalContainerEntityManagerFactoryBean();
		 factbean.setDataSource(getdata());		 
		 factbean.setPackagesToScan("in.sp.entity");
		 
		 //hibernate vendor use:
		 HibernateJpaVendorAdapter vendor=new HibernateJpaVendorAdapter();
		 factbean.setJpaVendorAdapter(vendor);
		 
	     // JPA Properties:(no use persistence.xml file)
	        Properties props = new Properties();
	        props.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
	        props.setProperty("hibernate.hbm2ddl.auto", "update");
	        props.setProperty("hibernate.show_sql", "true");
	         factbean.setJpaProperties(props);
		return factbean;
	}
	//in case of insertion:
	

    @Bean
    public JpaTransactionManager transactionManager(EntityManagerFactory emf) 
    {
        JpaTransactionManager txManager = new JpaTransactionManager();
        txManager.setEntityManagerFactory(emf);
        return txManager;
    }
 
	@Bean(name="daoobj")
	public studentdaoimpl getdao()
	{
		 studentdaoimpl dao=new studentdaoimpl();
		return dao;
	}

}
