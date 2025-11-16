package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import dao.InvoiceDAO;
import model.Invoice;


public class InvoiceController extends HttpServlet {

    private InvoiceDAO dao;

    @Override
    public void init() { dao = new InvoiceDAO(); }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("selectInvoicePage".equals(action)) {
            int customerId = Integer.parseInt(req.getParameter("customerId"));
            List<Invoice> list = dao.getUnpaidInvoice(customerId);
            req.setAttribute("listInvoice", list);
            req.getRequestDispatcher("SelectInvoiceView.jsp").forward(req, resp); 
        } else if ("detail".equals(action)) {
            int invoiceId = Integer.parseInt(req.getParameter("invoiceId"));
            Invoice invoice = dao.getInvoiceDetail(invoiceId);
            req.setAttribute("invoice", invoice);
            req.getRequestDispatcher("InvoiceDetailsView.jsp").forward(req, resp); 
        }
    }
}
