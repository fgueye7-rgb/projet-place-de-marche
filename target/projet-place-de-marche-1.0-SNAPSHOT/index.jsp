<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="sn.isep.modele.Utilisateur" %>
<% Utilisateur u = (Utilisateur) session.getAttribute("user"); %>
<h1>Place Marché 🛒</h1>
<% if(u==null){ %>
  <a href="login.jsp">Se connecter</a> | <a href="register.jsp">S'inscrire</a>
<% } else { %>
  <p>Bonjour <b><%= u.getNom() %></b> (<%= u.getRole() %>)</p>
  <a href="logout">Se déconnecter</a>
<% } %>