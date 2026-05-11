import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Exercise37_05 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            double loanAmount = Double.parseDouble(request.getParameter("loanAmount"));
            double annualInterestRate = Double.parseDouble(request.getParameter("annualInterestRate"));
            int numberOfYears = Integer.parseInt(request.getParameter("numberOfYears"));

            double monthlyInterestRate = annualInterestRate / 1200;

            double monthlyPayment = loanAmount * monthlyInterestRate /
                    (1 - 1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12));

            double totalPayment = monthlyPayment * numberOfYears * 12;

            out.println("<html><body>");
            out.println("<h2>Loan Payment Result</h2>");
            out.println("Loan Amount: $" + String.format("%.2f", loanAmount) + "<br>");
            out.println("Annual Interest Rate: " + annualInterestRate + "%<br>");
            out.println("Number of Years: " + numberOfYears + "<br><br>");
            out.println("Monthly Payment: $" + String.format("%.2f", monthlyPayment) + "<br>");
            out.println("Total Payment: $" + String.format("%.2f", totalPayment));
            out.println("</body></html>");

        } catch (Exception ex) {
            out.println("<html><body>");
            out.println("<h2>Error</h2>");
            out.println("Please enter valid numbers.</body></html>");
        }
    }
}