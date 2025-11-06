package in.sp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="std_table")
public class student 
{
	@Id
	@Column(name="std_id")
   private int id;
	
	@Column(name="std_name")
   private String name;
	
	@Column(name="std_rollno")
   private int rollno;
	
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
   public int getRollno() {
	return rollno;
   }
   public void setRollno(int rollno) {
	this.rollno = rollno;
   }
   public float getMarks() {
	return marks;
   }
   public void setMarks(float marks) {
	this.marks = marks;
   }
}
