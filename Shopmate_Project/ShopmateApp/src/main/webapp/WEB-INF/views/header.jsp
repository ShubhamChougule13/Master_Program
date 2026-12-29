
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>ShopMate - Online Shopping</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
    rel="stylesheet">

<!-- Bootstrap Icons -->
<link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<!-- External CSS -->
<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">

    <div class="container">

        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/home">

            <i class="bi bi-bag-heart-fill"></i> ShopMate

        </a>

        <button class="navbar-toggler" type="button"
            data-bs-toggle="collapse" data-bs-target="#navbarMenu">

            <span class="navbar-toggler-icon"></span>

        </button>

        <div class="collapse navbar-collapse" id="navbarMenu">

            <ul class="navbar-nav ms-auto">

                <!-- Home -->

                <li class="nav-item">

                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/home">
                        Home
                    </a>

                </li>

                <!-- Shop -->

                <li class="nav-item">

                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/shop">
                        Shop
                    </a>

                </li>

                <!-- Products -->

                <li class="nav-item">

                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/products">
                        Products
                    </a>

                </li>

                <!-- Links after login -->

                <c:if test="${not empty sessionScope.customerId}">

                    <li class="nav-item">

                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/cart">

                            <i class="bi bi-cart"></i> Cart

                        </a>

                    </li>

                    <li class="nav-item">

                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/profile">

                            <i class="bi bi-person-circle"></i> My Profile

                        </a>

                    </li>

                    <li class="nav-item">

                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/logout">

                            <i class="bi bi-box-arrow-right"></i> Logout

                        </a>

                    </li>

                </c:if>

                <!-- Links before login -->

                <c:if test="${empty sessionScope.customerId}">

                    <li class="nav-item">

                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/login">
                            Login
                        </a>

                    </li>

                    <li class="nav-item">

                        <a class="nav-link"
                           href="${pageContext.request.contextPath}/register">
                            Register
                        </a>

                    </li>

                </c:if>

            </ul>

        </div>

    </div>

</nav>
