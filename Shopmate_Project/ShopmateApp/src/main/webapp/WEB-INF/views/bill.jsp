
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.jsp" %>

<div class="container my-5">

    <div class="shop-heading">
        <h2>
            <i class="bi bi-receipt"></i>
            Order Invoice
        </h2>
        <p>Thank You For Shopping With ShopMate!</p>
    </div>

    <!-- Invoice Information -->

    <div class="cart-container mb-4">

        <div class="d-flex justify-content-between flex-wrap">

            <div>
                <p>
                    <strong>Invoice Date:</strong>
                    <span id="billDate"></span>
                </p>

                <p>
                    <strong>Invoice Status:</strong>
                    Order Preview
                </p>
            </div>

            <div>
                <h5>ShopMate</h5>
                <p>Thank you for your purchase!</p>
            </div>

        </div>

    </div>

    <div class="row g-4">

        <!-- Customer Information -->

        <div class="col-lg-7">

            <div class="cart-container">

                <h4 class="mb-4">
                    <i class="bi bi-person-circle"></i>
                    Customer Information
                </h4>

                <div class="mb-3">
                    <label class="form-label">Customer Name</label>
                    <input type="text"
                           class="form-control"
                           value="${customer.customername}"
                           readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Mobile Number</label>
                    <input type="text"
                           class="form-control"
                           value="${customer.mobile}"
                           readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email Address</label>
                    <input type="email"
                           class="form-control"
                           value="${customer.email}"
                           readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Delivery Address</label>
                    <textarea class="form-control"
                              rows="3"
                              readonly>${customer.address}</textarea>
                </div>

            </div>

        </div>

        <!-- Purchased Products and Order Summary -->

        <div class="col-lg-5">

            <div class="cart-container">

                <h4 class="mb-4">
                    <i class="bi bi-bag-check"></i>
                    Purchased Products
                </h4>

                <c:forEach var="product" items="${billProducts}">

                    <div class="d-flex justify-content-between align-items-center mb-3">

                        <div>
                            <strong>${product.productname}</strong>

                            <div class="text-muted">
                                Category: ${product.category}
                            </div>

                            <div class="text-muted">
                                Price: &#8377;${product.price}
                            </div>

                            <div class="text-muted">
                                Quantity: ${billQuantities[product.pid]}
                            </div>
                        </div>

                        <div>
                            <strong>
                                &#8377;${product.price * billQuantities[product.pid]}
                            </strong>
                        </div>

                    </div>

                </c:forEach>

                <hr>

                <!-- Bill Calculation -->

                <div class="d-flex justify-content-between mb-2">
                    <span>Subtotal</span>
                    <strong>&#8377;${billTotal}</strong>
                </div>

                <div class="d-flex justify-content-between mb-2">
                    <span>Delivery Charges</span>
                    <strong>&#8377;100</strong>
                </div>

                <hr>

                <div class="d-flex justify-content-between">
                    <h5>Grand Total</h5>

                    <h5 class="text-success">
                        &#8377;${billTotal + 100}
                    </h5>
                </div>

            </div>

        </div>

    </div>

    <!-- Invoice Actions -->

    <div class="text-center mt-4">

        <!-- Print Bill -->

        <button type="button"
                class="btn btn-primary me-2"
                onclick="window.print()">

            <i class="bi bi-printer"></i>
            Print Bill

        </button>

        <!-- Confirm and Place Order -->

        <form action="${pageContext.request.contextPath}/place-order"
              method="post"
              class="d-inline">

            <button type="submit"
                    class="btn btn-success">

                <i class="bi bi-check-circle"></i>
                Confirm and Place Order

            </button>

        </form>

    </div>

</div>

<script>
    document.getElementById("billDate").innerText =
        new Date().toLocaleDateString("en-IN");
</script>

<%@ include file="footer.jsp" %>
