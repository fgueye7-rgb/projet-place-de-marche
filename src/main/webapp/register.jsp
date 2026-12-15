<%@ page contentType="text/html;charset=UTF-8" %>
<h2>Inscription</h2>
<% if(request.getParameter("err")!=null){ %><p style="color:red"><%= request.getParameter("err") %></p><% } %>
<form action="register" method="post">
Nom: <input name="nom" required><br>
Email: <input name="email" type="email" required><br>
Téléphone: <input name="telephone"><br>
Mot de passe: <input name="motDePasse" type="password" required><br>
Role: <select name="role"><option value="CLIENT">CLIENT</option><option value="VENDEUR">VENDEUR</option></select><br>
<button>S'inscrire</button>
</form>
<a href="login.jsp">Déjà un compte ? Se connecter</a>