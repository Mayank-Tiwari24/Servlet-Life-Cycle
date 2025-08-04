import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class LifeCycle extends GenericServlet {


    public void init() throws ServletException{
        System.out.println("init called----servlet initialized");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("service() called - Handling request ");
        servletResponse.setContentType("text/html");
        PrintWriter out = servletResponse.getWriter();
        out.println("<h2> Hello from from lifecycle </h2>");
    }

    @Override
    public void destroy() {
        System.out.println("Destroy() called - servlet is destroyed... ");
    }
}
