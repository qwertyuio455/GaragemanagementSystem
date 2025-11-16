package controller;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

public class UserController extends HttpServlet {

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("LoginView.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDAO dao = new UserDAO();
        User u = dao.checkLogin(username, password);

        if (u == null) {
            req.setAttribute("message", "Sai username hoặc password!");
            req.getRequestDispatcher("LoginView.jsp").forward(req, resp);
        } else {

            HttpSession session = req.getSession();
            session.setAttribute("user", u);

            if (u.getRole().equalsIgnoreCase("customer")) {
                resp.sendRedirect("CustomerView.jsp");
            } else if (u.getRole().equalsIgnoreCase("salestaff")) {
                resp.sendRedirect("SalesStaffView.jsp");
            } else {
                req.setAttribute("message", "Role không hợp lệ!");
                req.getRequestDispatcher("LoginView.jsp").forward(req, resp);
            }
        }
    }
}