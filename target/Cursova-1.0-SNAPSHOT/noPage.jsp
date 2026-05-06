
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flower shop - 404</title>
    <link href="${pageContext.request.contextPath}/css/main.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/noPage.css" rel="stylesheet">
</head>
<body>

<header class="head">

    <div class="top">
        <div class="logo">

            <a href="${pageContext.request.contextPath}/">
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
            <button type="submit"><img src="${pageContext.request.contextPath}/img/search.png" alt="Search"></button>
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

<div class="noPage">

    404<br>
    PAGE NOT FOUND

</div>

<div class="end">
    <span>Created by Daniil Kuzmin</span>
</div>

</body>
</html>