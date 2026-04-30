<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- Importation de la JSTL version Jakarta (Namespace jakarta.tags.core) --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Spring 6 - Vue par Alias</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background-color: #f4f7f6;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
    }
    .card {
      background: white;
      padding: 2rem;
      border-radius: 10px;
      box-shadow: 0 4px 6px rgba(0,0,0,0.1);
      text-align: center;
      border-top: 5px solid #2c3e50;
    }
    h1 { color: #27ae60; }
    .details {
      text-align: left;
      background: #eee;
      padding: 10px;
      border-radius: 5px;
      font-family: monospace;
      margin-top: 20px;
    }
    .badge {
      background: #3498db;
      color: white;
      padding: 3px 8px;
      border-radius: 4px;
      font-size: 0.8em;
    }
  </style>
</head>
<body>

<div class="card">
  <h1>✅ Succès !</h1>
  <p>Le <strong>XmlViewResolver</strong> a fonctionné.</p>

  <div class="details">
    <strong>Indirection réussie :</strong><br>
    Le Controller a renvoyé : <span class="badge">maVueAlias</span><br>
    Fichier affiché : <span class="badge">page-reelle.jsp</span>
  </div>

  <p style="margin-top:20px; color: #7f8c8d; font-size: 0.9em;">
    Environnement : Spring 6.1 | Jakarta EE 10 | Tomcat 10.1
  </p>
</div>

</body>
</html>