
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="header.jsp" %>

<div class="container my-5">

    <div class="shop-heading">
        <h2>My Shopping Cart</h2>
        <p>Products you have added to your cart.</p>
    </div>

    <c:choose>

        <c:when test="${empty cartProducts}">

            <div class="text-center my-5">
                <h4>Your cart is empty!</h4>
                <p>Start shopping and add some products.</p>

                <a href="${pageContext.request.contextPath}/shop"
                   class="btn btn-primary">
                    Continue Shopping
                </a>
            </div>

        </c:when>

        <c:otherwise>

            <div class="cart-container">

                <div class="table-responsive">

                    <table class="table align-middle cart-table">

                        <thead>
                            <tr>
                                <th>Product</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th>Subtotal</th>
                                <th>Action</th>
                            </tr>
                        </thead>

                        <tbody>

                            <c:forEach var="product" items="${cartProducts}">

                                <tr>

                                    <td>
                                        <div class="d-flex align-items-center gap-3">

                                            <img
                                                src="${pageContext.request.contextPath}/${product.imageurl}"
                                                alt="${product.productname}"
                                                class="cart-product-image">

                                            <div>
                                                <h6>${product.productname}</h6>
                                                <small>${product.category}</small>
                                            </div>

                                        </div>
                                    </td>

                                    <td>
                                        &#8377;${product.price}
                                    </td>

                                    <td>

                                        <div class="quantity-box">

                                            <a href="${pageContext.request.contextPath}/decrease-cart/${product.pid}"
                                               class="quantity-btn">
                                                -
                                            </a>

                                            <span>
                                                ${cartQuantities[product.pid]}
                                            </span>

                                            <a href="${pageContext.request.contextPath}/increase-cart/${product.pid}"
                                               class="quantity-btn">
                                                +
                                            </a>

                                        </div>

                                    </td>

                                    <td>
                                        &#8377;${product.price * cartQuantities[product.pid]}
                                    </td>

                                    <td>
                                        <a href="${pageContext.request.contextPath}/remove-product-cart/${product.pid}"
                                           class="btn btn-danger btn-sm">
                                            Remove
                                        </a>
                                    </td>

                                </tr>

                            </c:forEach>

                        </tbody>

                    </table>

                </div>

            </div>

            <div class="cart-total-section text-end mt-4">

                <h4>
                    Total Amount: &#8377;${totalCartPrice}
                </h4>

                <a href="${pageContext.request.contextPath}/shop"
                   class="btn btn-secondary">
                    Continue Shopping
                </a>

				<a href="${pageContext.request.contextPath}/pay-now"
				   class="btn btn-success">
				    Proceed to Payment
				</a>

            </div>

        </c:otherwise>

    </c:choose>

</div>

<%@ include file="footer.jsp" %>
