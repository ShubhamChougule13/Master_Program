
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>

<!-- Hero Section -->

<section class="hero-section">

    <div class="container">

        <div class="row align-items-center">

            <div class="col-md-6">

                <h1>Discover Your Favourite Products</h1>

                <p>
                    Shop the latest products at amazing prices.
                    Quality products, great deals and easy shopping.
                </p>

                <a href="${pageContext.request.contextPath}/shop"
                   class="btn btn-primary">
                    Shop Now
                </a>

            </div>

            <div class="col-md-6">

				<img
				src="${pageContext.request.contextPath}/images/banner.jpg"
				class="img-fluid rounded"
				alt="ShopMate shopping">

            </div>

        </div>

    </div>

</section>


<!-- Categories Section -->

<section class="container my-5">

    <h2 class="section-title">Shop by Category</h2>

    <div class="row g-4">

        <div class="col-md-3 col-6">

            <div class="category-card">

                <i class="bi bi-phone"></i>

                <h5>Electronics</h5>

            </div>

        </div>

        <div class="col-md-3 col-6">

            <div class="category-card">

                <i class="bi bi-watch"></i>

                <h5>Accessories</h5>

            </div>

        </div>

        <div class="col-md-3 col-6">

            <div class="category-card">

                <i class="bi bi-bag"></i>

                <h5>Fashion</h5>

            </div>

        </div>

        <div class="col-md-3 col-6">

            <div class="category-card">

                <i class="bi bi-house"></i>

                <h5>Home & Living</h5>

            </div>

        </div>

    </div>

</section>


<!-- Featured Products Section -->

<section class="container my-5">

    <h2 class="section-title">Featured Products</h2>

    <div class="row g-4">

        <c:choose>

            <c:when test="${empty featuredProducts}">

                <div class="col-12 text-center">

                    <h5>No products available!</h5>

                </div>

            </c:when>

            <c:otherwise>

                <c:forEach var="product" items="${featuredProducts}">

                    <div class="col-md-3 col-6">

                        <div class="product-card">

                            <img
                                src="${pageContext.request.contextPath}/${product.imageurl}"
                                class="img-fluid"
                                alt="${product.productname}">

                            <h5>${product.productname}</h5>

                            <p>Category: ${product.category}</p>

                            <p>&#8377;${product.price}</p>

                            <a href="${pageContext.request.contextPath}/shop"
                               class="btn btn-outline-primary btn-sm">

                                View Product

                            </a>

                        </div>

                    </div>

                </c:forEach>

            </c:otherwise>

        </c:choose>

    </div>

    <div class="text-center mt-4">

        <a href="${pageContext.request.contextPath}/products"
           class="btn btn-primary">

            View All Products

        </a>

    </div>

</section>

<%@ include file="footer.jsp" %>
