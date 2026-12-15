package sn.isep.servlet;
import sn.isep.modele.*;
import sn.isep.service.AuthService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final AuthService auth = new AuthService();
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String roleStr = req.getParameter("role");
            Role role = roleStr != null && roleStr.equals("VENDEUR") ? Role.VENDEUR : Role.CLIENT;
            auth.inscrire(req.getParameter("nom"), req.getParameter("email"), req.getParameter("motDePasse"), req.getParameter("telephone"), role);
            resp.sendRedirect("login.jsp?ok=1");
        } catch (Exception e) {
            resp.sendRedirect("register.jsp?err=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }
}