package pharmacy.servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pharmacy.servlet.model.Customer;
import pharmacy.servlet.service.AuthService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

public class RegistrationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<body>");
        out.println("<h1>Registration Page</h1>");
        out.println("<form method='post' action='" + req.getContextPath() + "/registration'>");
        out.println("<div>");
        out.println("<input type='text' " + "name='login' " + "placeholder='login'>");
        out.println("</div>");
        out.println("<div>");
        out.println("<input type='text' " + "name='password' " + "placeholder='password'>");
        out.println("</div>");
        out.println("<div>");
        out.println("<input type=\"submit\" value=\"Register\"/>");
        out.println("</div>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        BufferedReader reader = req.getReader();
        String line;

        StringBuilder builder = new StringBuilder();
        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }

        String[] credentials = builder.toString().split("&");
        String login = credentials[0].split("=")[1];
        String password = credentials[1].split("=")[1];

        Customer customer = new Customer(login, password);

        AuthService.getData().save(customer);

        Writer out2 = resp.getWriter();
        out2.write("<html>");
        out2.write("<head>");
        out2.write("<title>My pharmacy</title>");
        out2.write("</head>");
        out2.write("<body>");
        out2.write("Registration successful");
        out2.write("</body>");
        out2.write("</html>");
        out2.close();
    }
}
