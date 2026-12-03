<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Музыкальный магазин</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main class="card">
    <h1 class="page-title">Музыкальный магазин</h1>

    <nav class="nav">
        <a href="${pageContext.request.contextPath}/artists">Исполнители</a>
        <a href="${pageContext.request.contextPath}/albums">Альбомы</a>
        <a href="${pageContext.request.contextPath}/compositions">Композиции</a>
        <a href="${pageContext.request.contextPath}/queries">Запросы</a>
    </nav>

    <ul class="menu">
        <li><b>Исполнители</b> — просмотр, добавление, изменение и удаление.</li>
        <li><b>Альбомы</b> — альбомы по исполнителям.</li>
        <li><b>Композиции</b> — композиции с автозаполнением полей.</li>
        <li><b>Запросы</b> — два отчёта.</li>
    </ul>
</main>
</body>
</html>
