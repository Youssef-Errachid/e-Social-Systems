package com.esocial.esocialsystems.servlets;

import com.esocial.esocialsystems.dao.ContributionDAO;
import com.esocial.esocialsystems.dao.EmployeeDAO;
import com.esocial.esocialsystems.dao.SalaryDeclarationDAO;
import com.esocial.esocialsystems.dao.SalaryDetailDAO;
import com.esocial.esocialsystems.entities.Employee;
import com.esocial.esocialsystems.entities.SalaryDeclaration;
import com.esocial.esocialsystems.entities.SalaryDetail;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/salarydetails")
public class SalaryDetailServlet extends HttpServlet {

    private SalaryDetailDAO salaryDetailDAO = new SalaryDetailDAO();
    private SalaryDeclarationDAO declarationDAO = new SalaryDeclarationDAO();
    private EmployeeDAO employeeDAO = new EmployeeDAO();
    private ContributionDAO contributionDAO = new ContributionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String declarationIdParam = request.getParameter("declarationId");

        if (declarationIdParam != null) {
            List<SalaryDetail> details =
                    salaryDetailDAO.findByDeclaration(Long.parseLong(declarationIdParam));
            request.setAttribute("details", details);
            request.setAttribute("declarationId", declarationIdParam);
        }

        List<SalaryDeclaration> declarations = declarationDAO.findAll();
        List<Employee> employees = employeeDAO.findAll();
        request.setAttribute("declarations", declarations);
        request.setAttribute("employees", employees);

        request.getRequestDispatcher("/WEB-INF/views/salarydetail/list.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long declarationId = Long.parseLong(request.getParameter("declarationId"));
        Long employeeId = Long.parseLong(request.getParameter("employeeId"));
        BigDecimal declaredSalary = new BigDecimal(request.getParameter("declaredSalary"));

        SalaryDeclaration declaration = declarationDAO.findById(declarationId);
        Employee employee = employeeDAO.findById(employeeId);

        SalaryDetail detail = new SalaryDetail(declaration, employee, declaredSalary);
        salaryDetailDAO.save(detail);

        contributionDAO.calculateAndSave(detail);

        response.sendRedirect(request.getContextPath() + "/salarydetails?declarationId=" + declarationId);
    }
}