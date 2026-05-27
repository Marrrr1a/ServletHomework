package pharmacy.servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pharmacy.servlet.model.Pill;
import pharmacy.servlet.service.PillService;

import java.io.IOException;
import java.io.PrintWriter;

public class PillServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setHeader("content-type", "text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        int articleNumber = Integer.parseInt(req.getParameter("articleNumber"));
        PillService pillService = new PillService();
        Pill pill = pillService.getPills(articleNumber);

        if (pill == null){
            out.println("<h1>Incorrect article number</h1>");
        } else {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>My pharmacy</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1> Article number: " + pill.getArticleNumber() + "<br> Name: " + pill.getName() +
                    "<br> Type: " + pill.getType() + "</h1>");
            out.println("</body>");
            out.println("</html>");
            out.close();
        }
    }
}
