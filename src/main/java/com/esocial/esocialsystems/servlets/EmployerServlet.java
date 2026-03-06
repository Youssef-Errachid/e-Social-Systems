package com.esocial.esocialsystems.servlets;

import com.esocial.esocialsystems.dao.EmployerDAO;
import com.esocial.esocialsystems.entities.Employer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/employers")
public class EmployerServlet extends HttpServlet {

    private EmployerDAO employerDAO = new EmployerDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String action = request.getParameter("action");
        if ("edit".equals(action)) {
            Long id = Long.parseLong(request.getParameter("id"));
            Employer employer = employerDAO.findById(id);
            request.setAttribute("employer", employer);
            request.getRequestDispatcher("/WEB-INF/views/employer/edit.jsp")
                    .forward(request, response);
        } else if (idParam != null) {
            Employer employer = employerDAO.findById(Long.parseLong(idParam));
            request.setAttribute("employer", employer);
            request.getRequestDispatcher("/WEB-INF/views/employer/detail.jsp")
                    .forward(request, response);
        } else {

            List<Employer> employers = employerDAO.findAll();
            request.setAttribute("employers", employers);
            request.getRequestDispatcher("/WEB-INF/views/employer/list.jsp")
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
            String companyName = request.getParameter("companyName");
            String sectorOfActivity = request.getParameter("sectorOfActivity");
            Employer employer = employerDAO.findById(id);
            if (employer != null) {
                employer.setCompanyName(companyName);
                employer.setSectorOfActivity(sectorOfActivity);
                employerDAO.update(employer);
            }
            response.sendRedirect(request.getContextPath() + "/employers");

        } else {
            String companyName = request.getParameter("companyName");
            String sectorOfActivity = request.getParameter("sectorOfActivity");
            Employer employer = new Employer(companyName, sectorOfActivity);
            employerDAO.save(employer);
            response.sendRedirect(request.getContextPath() + "/employers");
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Long id = Long.parseLong(request.getParameter("id"));
        employerDAO.delete(id);
        response.sendRedirect(request.getContextPath() + "/employers");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long id = Long.parseLong(request.getParameter("id"));
        String companyName = request.getParameter("companyName");
        String sectorOfActivity = request.getParameter("sectorOfActivity");

        Employer employer = employerDAO.findById(id);
        if (employer != null) {
            employer.setCompanyName(companyName);
            employer.setSectorOfActivity(sectorOfActivity);
            employerDAO.update(employer);
        }

        response.sendRedirect(request.getContextPath() + "/employers");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long id = Long.parseLong(request.getParameter("id"));
        employerDAO.delete(id);

        response.sendRedirect(request.getContextPath() + "/employers");
    }
}