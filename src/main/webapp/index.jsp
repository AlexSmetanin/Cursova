<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flower shop</title>
    <link href="${pageContext.request.contextPath}/css/main.css" rel="stylesheet">
</head>
<body>

<header class="head">

    <div class="top">
        <div class="logo">

            <a href="">
                <div>
                    <img class="imgLogo" src="${pageContext.request.contextPath}/img/icon.png" alt="">
                    <span>Flower Shop</span>
                </div>
            </a>

        </div>

        <form class="search" action="${pageContext.request.contextPath}/search" method="get">
            <label>
                <input type="text" name="q" placeholder="Search">
            </label>
            <button type="submit"><img src="img/search.png" alt="Search"></button>
        </form>

        <div class="cart">
            <img src="${pageContext.request.contextPath}/img/user.png" alt="user">
            <img src="${pageContext.request.contextPath}/img/cart.png" alt="cart">
        </div>
    </div>

    <div class="categories">

        <div>
            <a href="${pageContext.request.contextPath}/full/1">Full catalog</a>
        </div>

        <div>
            <a href="${pageContext.request.contextPath}/category/rose/1">Rose</a>
        </div>

        <div>
            <a href="${pageContext.request.contextPath}/category/tulip/1">Tulip</a>
        </div>

        <div>
            <a href="${pageContext.request.contextPath}/category/lily/1">Lily</a>
        </div>

    </div>

</header>

<div class="catalog">
    <c:forEach var="flower" items="${flowers}" begin="0" end="7">
        <a href="/item/${flower.id}">
            <div class="catalog_border">
                <div>
                    <img src="${flower.getImage(0)}" alt="${flower.name}">
                        <%--                    <img src="${pageContext.request.contextPath}/img/1/2.webp">--%>
                </div>
                <span class="name">${flower.getName()}</span>
                <span class="price">${flower.getPrice()} Euro</span>
                <p class="buy">
                    <span>
                        Buy
                    </span>
                </p>
            </div>
        </a>
    </c:forEach>
</div>

<div class="end">
    <span>Created by Daniil Kuzmin</span>
</div>

</body>
</html>