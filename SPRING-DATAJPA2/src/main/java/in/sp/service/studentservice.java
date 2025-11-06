package in.sp.service;
import in.sp.entity.*;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.repository.studentRepository;

@Service
  public class studentservice 
  {
	//get studentRepository reference and call it:
	   @Autowired
	  private studentRepository stdrepo;
	  public void setStdrepo(studentRepository stdrepo) {
		this.stdrepo = stdrepo;
	}
	  public student getstddetailsbyservice(String email)
	  {
		  //we call repository method here,no link like dao
		student std=stdrepo.findByEmail(email);
		
		return std;		  
	  }
	  //use anathor method:
	  public List<student> getallstddetailsgreatermarks(float marks)
	  {
		  return  stdrepo.findByMarksGreaterThan(marks);
		  
		  
	  }
  }