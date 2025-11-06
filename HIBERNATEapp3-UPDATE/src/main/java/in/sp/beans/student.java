package in.sp.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="std_data")
public class student 
{
	@Id
	@Column(name="std_rollno")
	private String stdrollno;
	
	@Column(name="std_name")
	private String stdname;
	
	@Column(name="std_college")
	private String stdcollege;
	
	
	public String getStdrollno() {
		return stdrollno;
	}
	public void setStdrollno(String stdrollno) {
		this.stdrollno = stdrollno;
	}
	public String getStdname() {
		return stdname;
	}
	public void setStdname(String stdname) {
		this.stdname = stdname;
	}
	public String getStdcollege() {
		return stdcollege;
	}
	public void setStdcollege(String stdcollege) {
		this.stdcollege = stdcollege;
	}
	

}
