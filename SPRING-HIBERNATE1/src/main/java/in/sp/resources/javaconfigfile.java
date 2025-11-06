package in.sp.resources;
import in.sp.dao.studentdaoimpl;

import java.util.Properties;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
public class javaconfigfile 
{
	@Bean
	public DriverManagerDataSource getdata()
	{
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/springhb_demo");
		ds.setUsername("root");
		ds.setPassword("wj28@krhpsalu");
		return ds;
	}
	
	@Bean
	public LocalSessionFactoryBean getlocalbean()
	{
		LocalSessionFactoryBean lbn = new LocalSessionFactoryBean();
		lbn.setDataSource(getdata());   // set database config

		// Set Hibernate properties including dialect
		Properties props = new Properties();
		props.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		props.setProperty("hibernate.show_sql", "true");
		props.setProperty("hibernate.hbm2ddl.auto", "update");

		lbn.setHibernateProperties(props);

		// ✅ Important: set entity package
		//lbn.setPackagesToScan("in.sp.beans");  // update this to your actual package where @Entity classes are present

		return lbn;
	}
	
	@Bean
	public HibernateTransactionManager gettransaction(SessionFactory sf)
	{
		HibernateTransactionManager trans = new HibernateTransactionManager();
		trans.setSessionFactory(sf);  // ✅ Spring will inject SessionFactory here
		return trans;
	}
	
	@Bean
	public HibernateTemplate gethtemplate(SessionFactory sessionFact)
	{
		 HibernateTemplate ht=new HibernateTemplate();
		   ht.setSessionFactory(sessionFact);	   
		return ht;
	}
	@Bean(name="daoobj")
	public studentdaoimpl getdao(SessionFactory sf)
	{
		 studentdaoimpl dao=new studentdaoimpl();
		  dao.setHibernatetemp(gethtemplate(sf));
		return dao;
	}
	
}
