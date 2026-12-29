
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.jsp" %>

<div class="container my-5">

    <div class="shop-heading">
        <h2>Our Products</h2>
        <p>Browse our complete product collection.</p>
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

    <div class="row g-4">

        <c:forEach var="product" items="${products}">

            <div class="col-md-3 col-6">

                <div class="product-card">

                    <img src="${pageContext.request.contextPath}/${product.imageurl}"
                         alt="${product.productname}">

                    <h5>${product.productname}</h5>

                    <p>&#8377;${product.price}</p>

                    <a href="${pageContext.request.contextPath}/add-to-cart/${product.pid}?source=products"
                       class="btn btn-primary btn-sm">

                        <i class="bi bi-cart-plus"></i>
                        Add to Cart

                    </a>

                </div>

            </div>

        </c:forEach>

    </div>

</div>

<%@ include file="footer.jsp" %>
