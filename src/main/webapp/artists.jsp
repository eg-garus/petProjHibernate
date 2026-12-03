<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Исполнители</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main class="card">
    <h1 class="page-title">Исполнители</h1>

    <nav class="nav">
        <a href="${pageContext.request.contextPath}/">Главная</a>
        <a href="${pageContext.request.contextPath}/albums">Альбомы</a>
        <a href="${pageContext.request.contextPath}/compositions">Композиции</a>
        <a href="${pageContext.request.contextPath}/queries">Запросы</a>
    </nav>

    <form class="add-form" method="post" action="${pageContext.request.contextPath}/artists">
        <input type="hidden" name="action" value="save">
        <input type="hidden" name="id" value="${editArtist.id}">
        <input type="text" name="name" value="${editArtist.name}" placeholder="Имя исполнителя" required>
        <button type="submit" class="btn">${empty editArtist ? 'Добавить' : 'Сохранить'}</button>
        <c:if test="${not empty editArtist}">
            <a class="btn-small" href="${pageContext.request.contextPath}/artists">Отмена</a>
        </c:if>
    </form>

    <c:if test="${empty artists}">
        <p class="empty">Таблица пуста.</p>
    </c:if>

    <table class="data-table">
        <tr>
            <th>Id</th>
            <th>Имя</th>
            <th>Действия</th>
        </tr>
        <c:forEach var="a" items="${artists}">
            <tr>
                <td>${a.id}</td>
                <td>${a.name}</td>
                <td class="actions">
                    <a class="btn-small" href="${pageContext.request.contextPath}/artists?edit=${a.id}">Изменить</a>
                    <form class="inline" method="post" action="${pageContext.request.contextPath}/artists"
                          onsubmit="return confirm('Удалить исполнителя вместе с его альбомами и композициями?')">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${a.id}">
                        <button type="submit" class="btn-small danger">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>
</body>
</html>
