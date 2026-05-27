package pharmacy.servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pharmacy.servlet.model.Pill;
import pharmacy.servlet.service.PillService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class PillsCatalogServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setHeader("content-type", "text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        PillService pillService = new PillService();

        List <Pill> pills = pillService.getPills();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>My pharmacy</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Catalog of pills</h1>");
        for (Pill pill : pills) {
            out.println("<br>" + pill.getArticleNumber() + ". " + "<a href='http://localhost:8080/servlet-homework/pill?articleNumber="
                    + pill.getArticleNumber() + "'>" + pill.getName() + "</a>");
        }
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}
