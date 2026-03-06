package com.esocial.esocialsystems.servlets;

import com.esocial.esocialsystems.dao.ContributionDAO;
import com.esocial.esocialsystems.dao.EmployeeDAO;
import com.esocial.esocialsystems.entities.Contribution;
import com.esocial.esocialsystems.entities.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/contributions")
public class ContributionServlet extends HttpServlet {

    private ContributionDAO contributionDAO = new ContributionDAO();
    private EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String employeeIdParam = request.getParameter("employeeId");
        String employerIdParam = request.getParameter("employerId");

        if (employeeIdParam != null) {
            Long employeeId = Long.parseLong(employeeIdParam);
            Employee employee = employeeDAO.findById(employeeId);
            List<Contribution> contributions = contributionDAO.findByEmployee(employeeId);
            Long monthsDeclared = contributionDAO.getMonthsDeclaredByEmployee(employeeId);

            BigDecimal totalContributions = contributions.stream()
                    .map(Contribution::getTotalContribution)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            request.setAttribute("employee", employee);
            request.setAttribute("contributions", contributions);
            request.setAttribute("monthsDeclared", monthsDeclared);
            request.setAttribute("totalContributions", totalContributions);
            request.getRequestDispatcher("/WEB-INF/views/contribution/rights.jsp")
                    .forward(request, response);

        } else if (employerIdParam != null) {
            BigDecimal total = contributionDAO.getTotalByEmployer(Long.parseLong(employerIdParam));
            request.setAttribute("total", total);
            request.setAttribute("employerId", employerIdParam);
            request.getRequestDispatcher("/WEB-INF/views/contribution/total.jsp")
                    .forward(request, response);

        } else {
            List<Contribution> contributions = contributionDAO.findAll();
            List<Employee> employees = employeeDAO.findAll();
            request.setAttribute("contributions", contributions);
            request.setAttribute("employees", employees);
            request.getRequestDispatcher("/WEB-INF/views/contribution/list.jsp")
                    .forward(request, response);
        }
    }
}
