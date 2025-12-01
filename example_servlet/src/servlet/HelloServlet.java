package servlet;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//@WebServlet(value = "/HelloServlet",loadOnStartup = 1)
@WebServlet(value = "/HelloServlet")
public class HelloServlet implements Servlet {

    int num = 0;
    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
        System.out.println("init() 被调用");
    }

    @Override
    public ServletConfig getServletConfig() {
        return null;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        num++;
        System.out.println("service()被调用");
        System.out.println(num);
        System.out.println(Thread.currentThread().getName());

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        String method = httpServletRequest.getMethod();
        System.out.println(method);
        if (method.equals("GET")) {
            doGet();
        } else if (method.equals("POST")) {
            doPost();
        }
    }

    private void doPost() {
        System.out.println("doPost被调用");
    }

    private void doGet() {
        System.out.println("doGet被调用");
    }

    @Override
    public String getServletInfo() {
        return "";
    }

    @Override
    public void destroy() {

        System.out.println("destroy()被调用");
    }
}
