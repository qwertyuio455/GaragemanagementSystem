package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import dao.InvoiceDAO;
import dao.PaymentDAO;
import model.Invoice;


public class PaymentController extends HttpServlet {

    private PaymentDAO paymentDAO;
    private InvoiceDAO invoiceDAO;

    @Override
    public void init() {
        paymentDAO = new PaymentDAO();
        invoiceDAO = new InvoiceDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int invoiceId = Integer.parseInt(req.getParameter("invoiceId"));
        double amount = Double.parseDouble(req.getParameter("amount"));
        String method = req.getParameter("method");

        boolean ok = paymentDAO.savePayment(invoiceId, amount, method);
        if (ok) {
            invoiceDAO.updateStatus(invoiceId, "PAID");
            req.setAttribute("message", "Payment successful");
        } else {
            req.setAttribute("message", "Payment failed");
        }
        req.getRequestDispatcher("PaymentView.jsp").forward(req, resp);
    }
}
