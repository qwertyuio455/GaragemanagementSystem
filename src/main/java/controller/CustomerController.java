package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import dao.CustomerDAO;
import model.Customer;


public class CustomerController extends HttpServlet {

 private CustomerDAO dao;

 @Override
 public void init() { dao = new CustomerDAO(); }

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
         throws ServletException, IOException {

     String action = req.getParameter("action");
     if ("search".equals(action)) {
         String name = req.getParameter("name");
         List<Customer> list = dao.searchCustomer(name);
         req.setAttribute("listCustomer", list);      
         req.getRequestDispatcher("SearchCustomerView.jsp").forward(req, resp);
     } else { 
         req.getRequestDispatcher("SearchCustomerView.jsp").forward(req, resp); 
     }
 }
}
