
package com.practice;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;




public class RegisterServlet extends HttpServlet{
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException,IOException{
        response.setContentType("text/html");
        PrintWriter out=response.getWriter();
        out.println("<h2>welceome to register servlet</h2>");
        String name=request.getParameter("user name");
         String password=request.getParameter("user password");
          String email=request.getParameter("user mail");
           String course=request.getParameter("user course");
            String gender=request.getParameter("user gender");
             String cond=request.getParameter("condition");
             if(cond!=null){
             if(cond.equals("checked")){
                 out.println(name);
                 out.println(password);
                 out.println(email);
                 out.println(course);
                 out.println(gender);
                 RequestDispatcher rd=request.getRequestDispatcher("success");
             rd.forward(request,response);
             }}
             else{
                 out.println("<h2>you have not accepted terms and condition</h2>");
             }
             RequestDispatcher rd=request.getRequestDispatcher("index.html");
             rd.include(request,response);
    }
    
}
