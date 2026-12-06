<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, org.model.Patient" %>
<%
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des patients</title>
</head>
<body>
<h1>Liste des patients</h1>
<p><a href="<%= request.getContextPath() %>/patients/nouveau">+ Nouveau patient</a></p>
<table border="1" cellpadding="6">
    <thead>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Prénom</th>
        <th>Date de naissance</th>
        <th>Sexe</th>
        <th>Téléphone</th>
        <th>Email</th>
        <th>Adresse</th>
        <th>Groupe sanguin</th>
        <th>QR code</th>
    </tr>
    </thead>
    <tbody>
    <% if (patients != null) {
        for (Patient p : patients) { %>
    <tr>
        <td><%= p.getIdPatient() %></td>
        <td><%= p.getNom() %></td>
        <td><%= p.getPrenom() %></td>
        <td><%= p.getDateNaissance() %></td>
        <td><%= p.getSexe() %></td>
        <td><%= p.getTelephone() %></td>
        <td><%= p.getEmail() %></td>
        <td><%= p.getAdresse() %></td>
        <td><%= p.getGroupeSanguin() != null ? p.getGroupeSanguin().getLibelle() : "" %></td>
        <td>
            <% if (p.getQrcodeUrl() != null && !p.getQrcodeUrl().isEmpty()) { %>
            <img src="http://localhost:8081/<%= p.getQrcodeUrl() %>" width="80" alt="QR code">
            <% } %>
        </td>
    </tr>
    <%   }
    } %>
    </tbody>
</table>
</body>
</html>