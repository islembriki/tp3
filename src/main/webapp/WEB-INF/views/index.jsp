<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<%-- Détecte si la langue est l'arabe pour changer le sens de lecture --%>
<html lang="${pageContext.response.locale.language}"
      dir="${pageContext.response.locale.language == 'ar' ? 'rtl' : 'ltr'}">
<head>
    <meta charset="UTF-8">
    <title>Portail Etudiants</title>
    <style>
        body { font-family: sans-serif; text-align: center; margin-top: 50px; }
        .card { border: 1px solid #ccc; padding: 20px; display: inline-block; border-radius: 10px; min-width: 300px; }
    </style>
</head>
<body>
<div class="card">
    <h1>🚀 <spring:message code="bienvenue.titre" /></h1>
    <p><spring:message code="bienvenue.message" /></p>

    <p>Heure du serveur : ${heure}</p>
    <p>Config : ${clef}</p>

    <hr>
    <p><spring:message code="langue.choisir" /></p>
    <ul style="list-style: none; padding: 0;">
        <li><a href="?lang=fr">Français</a></li>
        <li><a href="?lang=en">English</a></li>
        <li><a href="?lang=ar">العربية</a></li>
    </ul>
</div>
</body>
</html>