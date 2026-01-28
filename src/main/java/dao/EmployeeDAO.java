package dao;
 
import java.util.List;
 
import javax.persistence.Query;
 
import org.hibernate.Session;
import org.hibernate.Transaction;
 
import entities.EmployeeEntity;
 
public class EmployeeDAO {
	Session session = null;
	
	public EmployeeDAO() throws Exception{
		super();
		this.session = HibernateSession.getSession();
	}
 
	public void addEmployee(EmployeeEntity emp)throws Exception{	
		Transaction trans = session.beginTransaction();
		
		session.persist(emp);
		trans.commit();	
	}
	
	public List<EmployeeEntity> findEmployees() throws Exception{
		Transaction trans = session.beginTransaction();
		Query q1 = session.createNamedQuery("EmployeeEntity.findAll");
		List<EmployeeEntity> result = q1.getResultList();
		trans.commit();	
		return result;
	}
}