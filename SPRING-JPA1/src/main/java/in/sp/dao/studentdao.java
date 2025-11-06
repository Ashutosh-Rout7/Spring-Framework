package in.sp.dao;
import in.sp.entity.student;

public interface studentdao 
{
	public void searchstudent(int id);
	 public void insertstudent(student std);
	  public void updatestudent(int id,float marks);
	   public void deletestudent(int id);

}
