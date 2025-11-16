package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import model.Invoice;

import java.io.IOException;

import dao.InvoiceDAO;
import dao.InvoiceLineDAO;


public class InvoiceLineController extends HttpServlet {

    private InvoiceLineDAO lineDAO;
    private InvoiceDAO invoiceDAO;

    @Override
    public void init() {
        lineDAO = new InvoiceLineDAO();
        invoiceDAO = new InvoiceDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int invoiceId = Integer.parseInt(req.getParameter("invoiceId"));
        int servicePartId = Integer.parseInt(req.getParameter("servicePartId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        try {
            // [M2-49][M2-50]
            lineDAO.addServicePart(invoiceId, servicePartId, quantity);
            // [M2-51][M2-52]
            Invoice invoice = invoiceDAO.getInvoiceDetail(invoiceId);
            req.setAttribute("invoice", invoice);
            req.getRequestDispatcher("InvoiceDetailsView.jsp").forward(req, resp); // [M2-53]
        } catch (Exception e) {
            // ngoại lệ mà bạn yêu cầu
            req.setAttribute("message", e.getMessage());
            req.getRequestDispatcher("AddServicePartView.jsp?invoiceId=" + invoiceId)
               .forward(req, resp);
        }
    }
}
