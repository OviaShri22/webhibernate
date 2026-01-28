package controllers;
 
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
 
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
 
import dao.EmployeeDAO;
import dao.QualificationDAO;
import entities.EmployeeEntity;
import entities.QualificationEntity;
 
//@WebServlet("/EmployeeController")
public class EmployeeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
 
    public EmployeeController() {
        super();
    }
 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        String action = request.getParameter("action");
        RequestDispatcher rd;
 
        try {
            EmployeeDAO dao = new EmployeeDAO();
 
            if ("display".equalsIgnoreCase(action)) {
                List<EmployeeEntity> employees = dao.findEmployees();
                request.setAttribute("list", employees);
                rd = request.getRequestDispatcher("allemp.jsp");
 
            } 
            else if ("insert".equalsIgnoreCase(action)) {
                String empid = request.getParameter("empid");
                String fname = request.getParameter("empfname");
                String lname = request.getParameter("emplname");
                String dobstr = request.getParameter("empdob");
 
                EmployeeEntity emp = new EmployeeEntity();
                emp.setEmpid(empid);
                emp.setEmpfname(fname);
                emp.setEmplname(lname);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date dob = sdf.parse(dobstr); 
                emp.setEmpdob(dob);
 
                
                String[] quals = request.getParameterValues("qual");
                List<QualificationEntity> qList = new ArrayList<>();
                if (quals != null) {
                    QualificationDAO qdao = new QualificationDAO();
                    for (String qid : quals) {
                        QualificationEntity q = qdao.findById(qid);
                        if (q != null) {
                            qList.add(q);
                        }
                    }
                }
                emp.setQual(qList);
 
                dao.addEmployee(emp);
 
                rd = request.getRequestDispatcher("index.jsp");
 
            } else if ("showInsert".equalsIgnoreCase(action)) {
                QualificationDAO qdao = new QualificationDAO();
                List<QualificationEntity> qlist = qdao.findAllQualifications();
                request.setAttribute("qualifications", qlist);
                rd = request.getRequestDispatcher("insertemp.jsp");
 
            } else {
                request.setAttribute("msg", "Unknown action");
                rd = request.getRequestDispatcher("index.jsp");
            }
 
            rd.forward(request, response);
 
        } catch (Exception e) {
            request.setAttribute("msg", "Error: " + e.getMessage());
            RequestDispatcher rd1 = request.getRequestDispatcher("index.jsp");
            rd1.forward(request, response);
        }
    }
}