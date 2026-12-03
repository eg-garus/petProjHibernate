<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Композиции</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
<main class="card">
    <h1 class="page-title">Композиции</h1>

    <nav class="nav">
        <a href="${pageContext.request.contextPath}/">Главная</a>
        <a href="${pageContext.request.contextPath}/artists">Исполнители</a>
        <a href="${pageContext.request.contextPath}/albums">Альбомы</a>
        <a href="${pageContext.request.contextPath}/queries">Запросы</a>
    </nav>


    <form class="add-form" method="post" action="${pageContext.request.contextPath}/compositions">
        <input type="hidden" name="action" value="save">
        <input type="hidden" name="id" value="${editComposition.id}">
        <div class="field">
            <input type="text" id="f-title" name="title" value="${editComposition.title}"
                   placeholder="Название композиции" required autocomplete="off"
                   data-url="${pageContext.request.contextPath}/autocomplete">
            <div id="ac-box" class="ac-box"></div>
        </div>
        <input type="number" id="f-duration" name="duration" value="${editComposition.duration}"
               placeholder="Длительность, сек" min="1" required>
        <select id="f-album" name="albumId" required>
            <option value="" ${empty editComposition ? 'disabled selected' : ''}>Альбом</option>
            <c:forEach var="al" items="${albums}">
                <option value="${al.id}" ${al.id == editComposition.album.id ? 'selected' : ''}>${al.title}</option>
            </c:forEach>
        </select>
        <button type="submit" class="btn">${empty editComposition ? 'Добавить' : 'Сохранить'}</button>
        <c:if test="${not empty editComposition}">
            <a class="btn-small" href="${pageContext.request.contextPath}/compositions">Отмена</a>
        </c:if>
    </form>

    <c:if test="${empty compositions}">
        <p class="empty">Таблица пуста.</p>
    </c:if>

    <table class="data-table">
        <tr>
            <th>Id</th>
            <th>Название</th>
            <th>Длительность, сек</th>
            <th>Альбом</th>
            <th>Действия</th>
        </tr>
        <c:forEach var="c" items="${compositions}">
            <tr>
                <td>${c.id}</td>
                <td>${c.title}</td>
                <td>${c.duration}</td>
                <td>${c.album.title}</td>
                <td class="actions">
                    <a class="btn-small" href="${pageContext.request.contextPath}/compositions?edit=${c.id}">Изменить</a>
                    <form class="inline" method="post" action="${pageContext.request.contextPath}/compositions"
                          onsubmit="return confirm('Удалить композицию?')">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${c.id}">
                        <button type="submit" class="btn-small danger">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <script src="${pageContext.request.contextPath}/js/autocomplete.js"></script>
</main>
</body>
</html>
