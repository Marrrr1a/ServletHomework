package pharmacy.servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pharmacy.servlet.model.Customer;
import pharmacy.servlet.service.AuthService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;


public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<body>");
        out.println("<h1>Authorization Page</h1>");
        out.println("<form method='post' action='" + request.getContextPath() + "/login'>");
        out.println("<div>");
        out.println("<input type='text' " + "name='login' " + "placeholder='login'>");
        out.println("</div>");
        out.println("<div>");
        out.println("<input type='text' " + "name='password' " + "placeholder='password'>");
        out.println("</div>");
        out.println("<div>");
        out.println("<input type=\"submit\" value=\"Login\"/>");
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

        boolean registered = AuthService.getData().identify(login, password);

        Writer out2 = resp.getWriter();
        out2.write("<html>");
        out2.write("<head>");
        out2.write("<title>My pharmacy</title>");
        out2.write("</head>");
        out2.write("<body>");

        if (registered) {
            out2.write("Customer is registered");

            Customer customer = new Customer(login, password);
            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("customer", customer);

        } else {
            out2.write("Customer not found <br>Please " + "<a href='http://localhost:8080/servlet-homework/registration"
                    + " '> " + "register" + "</a>" + " first" );
        }

        out2.write("</body>");
        out2.write("</html>");
        out2.close();
    }
}
