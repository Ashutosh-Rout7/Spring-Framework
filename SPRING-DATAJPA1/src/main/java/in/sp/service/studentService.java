package in.sp.service;
import in.sp.entity.*;
import in.sp.repository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class studentService
{
	private studentRepository stdrepo;
	
	@Autowired   //automatically object injected & we already use @repository inthat class
	public void setStdrepo(studentRepository stdrepo)
	{
		this.stdrepo = stdrepo;
	}
	//use crud operations here:bcz method is present inside studentrepository so create setter method:
	public void insertstddetailservice(student std)
	{
		try 
		{
			stdrepo.save(std);
			System.out.println("sccess");
		} catch (Exception e) 
		{
			System.out.println("failed");
			e.printStackTrace();
		}
		
		 //we can do many crud operations like update,delete,,select here by creating methods:

	}

}
