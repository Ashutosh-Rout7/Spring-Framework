package in.sp.dao;
import in.sp.entity.student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
public class studentdaoimpl implements studentdao
{
	@PersistenceContext    //no nedd to do manuallly:
	private EntityManager manager;

	public void setManeger(EntityManager manager) 
	{
		this.manager = manager;
	}

	@Override
	public void searchstudent(int id)
	{
		try 
		{
			//inject the entitymanager object by using @persistancecontext annotation
	        student std= manager.find(student.class, id);
	         System.out.println(std.getName());
	         System.out.println(std.getRollno());
	         System.out.println(std.getMarks());
		}
		catch (Exception e) 
		{
			System.out.println("not found");
			e.printStackTrace();
		}
		
				
	}

	@Transactional
	@Override
	public void insertstudent(student std) 
	{
		try 
		{
			manager.persist(std);
			System.out.println("inserted");
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("insertion failed");
		}
		
	}

	@Override
	public void updatestudent(int id, float marks) 
	{
		
		
	}

	@Override
	public void deletestudent(int id)
	{
		
		
	}

}
