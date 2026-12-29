
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.jsp" %>

<div class="container my-5">

    <div class="shop-heading">

        <h2>Explore Our Products</h2>

        <p>Find the best products for your everyday needs.</p>

    </div>

    <!-- Add to Cart Message -->

    <c:if test="${not empty msg}">
        <div class="alert alert-success alert-dismissible fade show"
             role="alert">

            ${msg}

            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert">
            </button>

        </div>
    </c:if>

    <div class="row">

        <!-- Category Sidebar -->

        <div class="col-md-3">

            <div class="category-sidebar">

                <h4>Categories</h4>

                <ul class="list-group">

                    <li class="list-group-item">
                        <a href="${pageContext.request.contextPath}/shop">
                            All Products
                        </a>
                    </li>

                    <li class="list-group-item">Electronics</li>
                    <li class="list-group-item">Fashion</li>
                    <li class="list-group-item">Accessories</li>
                    <li class="list-group-item">Footwear</li>

                </ul>

            </div>

        </div>

        <!-- Product Area -->

        <div class="col-md-9">

            <div class="row g-4">

                <c:forEach var="product" items="${products}">

                    <div class="col-md-4 col-6">

                        <div class="product-card">

                            <img
                                src="${pageContext.request.contextPath}/${product.imageurl}"
                                alt="${product.productname}">

                            <h5>${product.productname}</h5>

                            <p>${product.category}</p>

                            <p>&#8377;${product.price}</p>

                            <a href="${pageContext.request.contextPath}/add-to-cart/${product.pid}?source=shop"
                               class="btn btn-primary btn-sm">

                                <i class="bi bi-cart-plus"></i>
                                Add to Cart

                            </a>

                        </div>

                    </div>

                </c:forEach>

            </div>

        </div>

    </div>

</div>

<%@ include file="footer.jsp" %>
