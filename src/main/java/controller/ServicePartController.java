package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import dao.ServicePartDAO;
import model.ServicePart;


public class ServicePartController extends HttpServlet {

    private ServicePartDAO servicePartDAO;

    @Override
    public void init() {
        servicePartDAO = new ServicePartDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "search";

        switch (action) {
            case "detail":
                showDetail(req, resp);
                break;
            case "search":
            default:
                search(req, resp);
                break;
        }
    }

    private void search(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword = req.getParameter("keyword");
        if (keyword != null) {
            List<ServicePart> list = servicePartDAO.searchServicePart(keyword);
            req.setAttribute("listServicePart", list);
        }
        req.getRequestDispatcher("SearchView.jsp").forward(req, resp);
    }

    private void showDetail(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        ServicePart sp = servicePartDAO.getDetail(id);
        req.setAttribute("servicePart", sp);
        req.getRequestDispatcher("DetailView.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
