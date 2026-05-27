package pharmacy.servlet.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import pharmacy.servlet.model.Customer;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

public class AuthFilter implements Filter {
    private boolean active = true;
    public void init(FilterConfig filterConfig) throws ServletException {
        active = filterConfig.getInitParameter("active").equals("true");
    }

    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpSession session = request.getSession();

        Customer customer = (Customer) session.getAttribute("customer");
        String url = request.getRequestURL().toString();

        if ((customer != null) || (url.contains("/login")) || (url.contains("/registration")) || !active) {
            filterChain.doFilter(servletRequest,servletResponse);
        } else {
            PrintWriter out = servletResponse.getWriter();
            out.println("<br> catalog is available only for registered users");
        }
    }
}
