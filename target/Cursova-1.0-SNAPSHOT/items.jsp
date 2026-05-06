<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.io.PrintWriter" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Flower shop - ${flowers.getName()}</title>
    <link href="${pageContext.request.contextPath}/css/main.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/item.css" rel="stylesheet">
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

<div class="item">
    <div class="itembox">
        <div class="slideshow">
            <c:forEach var="image" items="${flowers.getImages()}" begin="0" end="${flowers.getImageSize()}">
                <div class="slide fade">
                    <img src="${pageContext.request.contextPath}${image}" alt="1"/>
                </div>
            </c:forEach>
            <a class="prev" onclick="changeSlide(-1)">❮</a>
            <a class="next" onclick="changeSlide(1)">❯</a>
        </div>
        <div class="fade info">
            <div>
                ${flowers.getName()}
            </div>
            <div>
                Category: <a
                    href="/category/${flowers.getCategory()}/1"> ${flowers.getCategory().toUpperCase().charAt(0)}${flowers.getCategory().substring(1)} </a>
            </div>
            <div>
                ${flowers.getPrice()} EURO
            </div>
            <div>
                ${flowers.getDescription()}
            </div>
            <div class="buy">
                Buy
            </div>
        </div>
    </div>
</div>

</body>

<script>

    let slideIndex = 1;
    showSlides(slideIndex);

    function changeSlide(n) {
        showSlides(slideIndex += n);
    }

    function showSlides(n) {
        let i;
        let slides = document.getElementsByClassName("slide");
        if (n > slides.length) {
            slideIndex = 1
        }
        if (n < 1) {
            slideIndex = slides.length
        }
        for (i = 0; i < slides.length; i++) {
            slides[i].style.display = "none";
        }
        slides[slideIndex - 1].style.display = "block";
    }

</script>

</html>