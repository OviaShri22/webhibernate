import java.util.List;

import dao.EmployeeDAO;
import entities.EmployeeEntity;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			EmployeeDAO dao = new EmployeeDAO();
			List<EmployeeEntity> l1 = dao.findAllEmployees();
			System.out.println(l1);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
