package com.esocial.esocialsystems.servlets;

import com.esocial.esocialsystems.dao.EmployeeDAO;
import com.esocial.esocialsystems.dao.EmployerDAO;
import com.esocial.esocialsystems.entities.Employee;
import com.esocial.esocialsystems.entities.Employer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

    private EmployeeDAO employeeDAO = new EmployeeDAO();
    private EmployerDAO employerDAO = new EmployerDAO();

    // GET - list all employees or by employer
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String employerIdParam = request.getParameter("employerId");
        String idParam = request.getParameter("id");
        String action = request.getParameter("action"); // ADD THIS LINE

        if ("edit".equals(action)) {
            // EDIT must be FIRST before other checks
            Long id = Long.parseLong(request.getParameter("id"));
            Employee employee = employeeDAO.findById(id);
            List<Employer> employers = employerDAO.findAll();
            request.setAttribute("employee", employee);
            request.setAttribute("employers", employers);
            request.getRequestDispatcher("/WEB-INF/views/employee/edit.jsp")
                    .forward(request, response);

        } else if (idParam != null) {
            Employee employee = employeeDAO.findById(Long.parseLong(idParam));
            request.setAttribute("employee", employee);
            request.getRequestDispatcher("/WEB-INF/views/employee/detail.jsp")
                    .forward(request, response);

        } else if (employerIdParam != null) {
            List<Employee> employees = employeeDAO.findByEmployer(Long.parseLong(employerIdParam));
            request.setAttribute("employees", employees);
            request.setAttribute("employerId", employerIdParam);
            request.getRequestDispatcher("/WEB-INF/views/employee/list.jsp")
                    .forward(request, response);

        } else {
            List<Employee> employees = employeeDAO.findAll();
            List<Employer> employers = employerDAO.findAll();
            request.setAttribute("employees", employees);
            request.setAttribute("employers", employers);
            request.getRequestDispatcher("/WEB-INF/views/employee/list.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getParameter("_method");

        if ("DELETE".equals(method)) {
            handleDelete(request, response);

        } else if ("PUT".equals(method)) {
            Long id = Long.parseLong(request.getParameter("id"));
            String fullName = request.getParameter("fullName");
            BigDecimal monthlySalary = new BigDecimal(request.getParameter("monthlySalary"));
            Long employerId = Long.parseLong(request.getParameter("employerId"));
            Employee employee = employeeDAO.findById(id);
            if (employee != null) {
                employee.setFullName(fullName);
                employee.setMonthlySalary(monthlySalary);
                employee.setEmployer(employerDAO.findById(employerId));
                employeeDAO.update(employee);
            }
            response.sendRedirect(request.getContextPath() + "/employees");

        } else {
            String fullName = request.getParameter("fullName");
            BigDecimal monthlySalary = new BigDecimal(request.getParameter("monthlySalary"));
            Long employerId = Long.parseLong(request.getParameter("employerId"));
            Employer employer = employerDAO.findById(employerId);
            Employee employee = new Employee(fullName, monthlySalary, employer);
            employeeDAO.save(employee);
            response.sendRedirect(request.getContextPath() + "/employees");
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        employeeDAO.delete(id);
        response.sendRedirect(request.getContextPath() + "/employees");
    }
}