<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, org.model.GroupeSanguin" %>
<%
    List<GroupeSanguin> groupes = (List<GroupeSanguin>) request.getAttribute("groupes");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nouveau patient</title>
</head>
<body>
<h1>Nouveau patient</h1>
<form action="<%= request.getContextPath() %>/patients/ajouter" method="post">
    <p><label>Nom <input type="text" name="nom" maxlength="100" required></label></p>
    <p><label>Prénom <input type="text" name="prenom" maxlength="100" required></label></p>
    <p><label>Date de naissance <input type="date" name="dateNaissance" required></label></p>
    <p>Sexe
        <label><input type="radio" name="sexe" value="M" required> M</label>
        <label><input type="radio" name="sexe" value="F"> F</label>
    </p>
    <p><label>Téléphone <input type="text" name="telephone" maxlength="20"></label></p>
    <p><label>Email <input type="email" name="email" maxlength="25"></label></p>
    <p><label>Adresse <textarea name="adresse"></textarea></label></p>
    <p><label>Groupe sanguin
        <select name="idGroupeSanguin" required>
            <% if (groupes != null) {
                for (GroupeSanguin g : groupes) { %>
            <option value="<%= g.getIdGroupeSanguin() %>"><%= g.getLibelle() %></option>
            <%   }
            } %>
        </select>
    </label></p>
    <p>
        <button type="submit">Enregistrer</button>
        <a href="patients">Annuler</a>
    </p>
</form>
</body>
</html>