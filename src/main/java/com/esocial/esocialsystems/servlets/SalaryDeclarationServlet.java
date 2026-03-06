package com.esocial.esocialsystems.servlets;

import com.esocial.esocialsystems.dao.EmployerDAO;
import com.esocial.esocialsystems.dao.SalaryDeclarationDAO;
import com.esocial.esocialsystems.entities.Employer;
import com.esocial.esocialsystems.entities.SalaryDeclaration;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/declarations")
public class SalaryDeclarationServlet extends HttpServlet {

    private SalaryDeclarationDAO declarationDAO = new SalaryDeclarationDAO();
    private EmployerDAO employerDAO = new EmployerDAO();

    // GET - list all declarations
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String employerIdParam = request.getParameter("employerId");

        if (idParam != null) {
            SalaryDeclaration declaration = declarationDAO.findById(Long.parseLong(idParam));
            request.setAttribute("declaration", declaration);
            request.getRequestDispatcher("/WEB-INF/views/declaration/detail.jsp")
                    .forward(request, response);

        } else if (employerIdParam != null) {
            List<SalaryDeclaration> declarations =
                    declarationDAO.findByEmployer(Long.parseLong(employerIdParam));
            request.setAttribute("declarations", declarations);
            request.getRequestDispatcher("/WEB-INF/views/declaration/list.jsp")
                    .forward(request, response);

        } else {
            List<SalaryDeclaration> declarations = declarationDAO.findAll();
            List<Employer> employers = employerDAO.findAll();
            request.setAttribute("declarations", declarations);
            request.setAttribute("employers", employers);
            request.getRequestDispatcher("/WEB-INF/views/declaration/list.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getParameter("_method");

        if ("DELETE".equals(method)) {
            handleDelete(request, response);

        } else {
            Long employerId = Long.parseLong(request.getParameter("employerId"));
            int month = Integer.parseInt(request.getParameter("declarationMonth"));
            int year = Integer.parseInt(request.getParameter("declarationYear"));

            if (declarationDAO.exists(employerId, month, year)) {
                request.setAttribute("error",
                        "A declaration already exists for this employer, month and year!");
                List<SalaryDeclaration> declarations = declarationDAO.findAll();
                List<Employer> employers = employerDAO.findAll();
                request.setAttribute("declarations", declarations);
                request.setAttribute("employers", employers);
                request.getRequestDispatcher("/WEB-INF/views/declaration/list.jsp")
                        .forward(request, response);
                return;
            }

            Employer employer = employerDAO.findById(employerId);
            SalaryDeclaration declaration = new SalaryDeclaration(
                    employer, month, year, LocalDate.now());
            declarationDAO.save(declaration);
            response.sendRedirect(request.getContextPath() + "/declarations");
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        declarationDAO.delete(id);
        response.sendRedirect(request.getContextPath() + "/declarations");
    }
}