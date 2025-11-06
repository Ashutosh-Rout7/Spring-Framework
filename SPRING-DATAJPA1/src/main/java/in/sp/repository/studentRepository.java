package in.sp.repository;
import in.sp.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepository extends JpaRepository<student, Integer>   
{
	//this our custom repository://Integer is our id datatype
	//here the all the methods present inside jparepository only we use it:
	
	

}
