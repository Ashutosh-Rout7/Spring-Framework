package in.sp.dao;

import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.transaction.annotation.Transactional;

import in.sp.beans.student;

public class studentdaoimpl implements studentdao {

	private HibernateTemplate hibernatetemp;

	// Setter injection for HibernateTemplate
	public void setHibernatetemp(HibernateTemplate hibernatetemp) {
		this.hibernatetemp = hibernatetemp;
	}

	@Override
	@Transactional  // ✅ Use Spring's annotation to allow write operation
	public void addstddetails(student std) {
		try {
			hibernatetemp.save(std);
			System.out.println("success");
		} catch (Exception e) {
			System.out.println("failed");
			e.printStackTrace();
		}
	}
}
