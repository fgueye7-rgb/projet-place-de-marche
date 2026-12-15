package sn.isep.servlet;
import sn.isep.modele.Utilisateur;
import sn.isep.service.AuthService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final AuthService auth = new AuthService();
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Utilisateur u = auth.connecter(req.getParameter("email"), req.getParameter("motDePasse"));
            req.getSession().setAttribute("user", u);
            resp.sendRedirect("index.jsp");
        } catch (Exception e) {
            resp.sendRedirect("login.jsp?err=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }
}