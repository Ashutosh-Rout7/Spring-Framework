package in.sp.repository;
import in.sp.entity.*;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepository extends JpaRepository<student, Integer>
{
  //use query method here:(our custom method)
	public student findByEmail(String email);  //we provide student bcz our getting values
	                                              //in form of student.
	                                            //automatically my sql query generated i.e 
	                                                //  select * from student where email=?
	
	public List<student> findByMarksGreaterThan(float marks);
}


//here this interface treat as dao interface
  //so create a class we call service class but not implemented, here we create directly.