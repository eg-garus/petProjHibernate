<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Запросы</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main class="card">
    <h1 class="page-title">Запросы</h1>

    <nav class="nav">
        <a href="${pageContext.request.contextPath}/">Главная</a>
        <a href="${pageContext.request.contextPath}/artists">Исполнители</a>
        <a href="${pageContext.request.contextPath}/albums">Альбомы</a>
        <a href="${pageContext.request.contextPath}/compositions">Композиции</a>
    </nav>

    <h2 class="query-title">Запрос 1. Самая короткая композиция каждого альбома</h2>
    <p class="query-desc">
        Таблицы: album + composition. Композиции короче 5 минут (300 секунд) исключены
        из расчёта.
    </p>

    <table class="data-table">
        <tr>
            <th>Альбом</th>
            <th>Самая короткая, сек</th>
            <th>Мин:сек</th>
        </tr>
        <c:forEach var="r" items="${shortest}">
            <tr>
                <td>${r[0]}</td>
                <td>${r[1]}</td>
                <td>${r[2]}</td>
            </tr>
        </c:forEach>
    </table>

    <h2 class="query-title">Запрос 2. Статистика по исполнителям</h2>
    <p class="query-desc">
        Таблицы: artist + album + composition. Для каждого исполнителя: количество
        альбомов и суммарная длительность всех его композиций.
    </p>

    <table class="data-table">
        <tr>
            <th>Исполнитель</th>
            <th>Альбомов</th>
            <th>Всего, сек</th>
            <th>Мин:сек</th>
        </tr>
        <c:forEach var="r" items="${stats}">
            <tr>
                <td>${r[0]}</td>
                <td>${r[1]}</td>
                <td>${r[2]}</td>
                <td>${r[3]}</td>
            </tr>
        </c:forEach>
    </table>
</main>
</body>
</html>
