<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Альбомы</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main class="card">
    <h1 class="page-title">Альбомы</h1>

    <nav class="nav">
        <a href="${pageContext.request.contextPath}/">Главная</a>
        <a href="${pageContext.request.contextPath}/artists">Исполнители</a>
        <a href="${pageContext.request.contextPath}/compositions">Композиции</a>
        <a href="${pageContext.request.contextPath}/queries">Запросы</a>
    </nav>

    <form class="add-form" method="post" action="${pageContext.request.contextPath}/albums">
        <input type="hidden" name="action" value="save">
        <input type="hidden" name="id" value="${editAlbum.id}">
        <input type="text" name="title" value="${editAlbum.title}" placeholder="Название альбома" required>
        <input type="text" name="genre" value="${editAlbum.genre}" placeholder="Жанр" required>
        <select name="artistId" required>
            <option value="" ${empty editAlbum ? 'disabled selected' : ''}>Исполнитель</option>
            <c:forEach var="a" items="${artists}">
                <option value="${a.id}" ${a.id == editAlbum.artist.id ? 'selected' : ''}>${a.name}</option>
            </c:forEach>
        </select>
        <button type="submit" class="btn">${empty editAlbum ? 'Добавить' : 'Сохранить'}</button>
        <c:if test="${not empty editAlbum}">
            <a class="btn-small" href="${pageContext.request.contextPath}/albums">Отмена</a>
        </c:if>
    </form>

    <c:if test="${empty albums}">
        <p class="empty">Таблица пуста.</p>
    </c:if>

    <table class="data-table">
        <tr>
            <th>Id</th>
            <th>Название</th>
            <th>Жанр</th>
            <th>Исполнитель</th>
            <th>Действия</th>
        </tr>
        <c:forEach var="al" items="${albums}">
            <tr>
                <td>${al.id}</td>
                <td>${al.title}</td>
                <td>${al.genre}</td>
                <td>${al.artist.name}</td>
                <td class="actions">
                    <a class="btn-small" href="${pageContext.request.contextPath}/albums?edit=${al.id}">Изменить</a>
                    <form class="inline" method="post" action="${pageContext.request.contextPath}/albums"
                          onsubmit="return confirm('Удалить альбом вместе с его композициями?')">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${al.id}">
                        <button type="submit" class="btn-small danger">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>
</body>
</html>
