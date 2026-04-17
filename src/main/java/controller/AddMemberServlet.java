package controller;

import jakarta.servlet.http.*;
import java.io.*;
import dao.MemberDao;
import model.Member;

public class AddMemberServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String plan = request.getParameter("plan");

        Member m = new Member(0, name, email, phone, plan);
        MemberDao dao = new MemberDao();

        try {
            dao.addMember(m);
            response.sendRedirect("viewMembers.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addMember.jsp?error=true");
        }
    }
}
