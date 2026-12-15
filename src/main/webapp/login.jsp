<%@ page contentType="text/html;charset=UTF-8" %>
<h2>Connexion</h2>
<% if(request.getParameter("ok")!=null){ %><p style="color:green">Compte créé ! Connecte-toi.</p><% } %>
<% if(request.getParameter("err")!=null){ %><p style="color:red"><%= request.getParameter("err") %></p><% } %>
<form action="login" method="post">
Email: <input name="email" type="email" required><br>
Mot de passe: <input name="motDePasse" type="password" required><br>
<button>Se connecter</button>
</form>
<a href="register.jsp">Pas encore de compte ? S'inscrire</a>