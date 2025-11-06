package in.sp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="student")   //table name
@NamedQueries({
	
@NamedQuery(name="getallstddetails",query="select s from student s"),
@NamedQuery(name="getstddetailsbyid",query = "select s from student s where s.id=:stdid")
})
public class student 
{
	@Id
	@Column(name="std_id")
	private int id;
	
	@Column(name="std_name")
	private String name;
	
	@Column(name="std_email")
	private String email;
	
	@Column(name="std_marks")
	private float marks;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public float getMarks() {
		return marks;
	}
	public void setMarks(float marks) {
		this.marks = marks;
	}
	

}
